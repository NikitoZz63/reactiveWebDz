import http from 'k6/http';
import { sleep, check } from 'k6';

export const options = {
    vus: 15,              // количество виртуальных пользователей
    duration: '10s',      // длительность теста
};

const BASE_URL = 'http://localhost:8080/order';

export default function () {

    const uniqueId = (__VU * 1_000_000) + __ITER;

    const createRes = http.post(
        BASE_URL,
        JSON.stringify( {
            id: parseInt(uniqueId),
            items: ['item1', 'item2', 'item3']
    }),
    { headers: { 'Content-Type': 'application/json' } }
    );


    check(createRes, {
        'create 201/200': (r) => r.status === 201 || r.status === 200,
    });

    const id = createRes.json('id');

    if (id) {
        const getRes = http.get(`${BASE_URL}/${id}`);
        check(getRes, {
            'get status 200': (r) => r.status === 200,
        });
    }

    if (id) {
        const delRes = http.del(`${BASE_URL}/${id}`);
        check(delRes, {
            'delete 204/200': (r) => r.status === 204 || r.status === 200,
        });
    }

    const listRes = http.get(BASE_URL);
    check(listRes, {
        'list status 200': (r) => r.status === 200,
    });


    sleep(1); // пауза между запросами, имитируем реального пользователя
}

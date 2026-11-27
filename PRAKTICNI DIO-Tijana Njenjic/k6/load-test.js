import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
    vus: 10,
    duration: '2m',
};

const BASE_URL = 'http://localhost:8080';

export default function () {
    const endpoints = [
        '/api/vlasnici',
        '/api/ljubimci',
        '/api/veterinari',
        '/api/pregledi',
        '/api/terapije',
    ];

    const endpoint = endpoints[Math.floor(Math.random() * endpoints.length)];

    const response = http.get(`${BASE_URL}${endpoint}`);

    check(response, {
        'status je 200': (r) => r.status === 200,
    });

    sleep(1);
}
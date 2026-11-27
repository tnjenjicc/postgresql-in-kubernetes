import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
    vus: 20,
    duration: '5m',

    thresholds: {
        http_req_failed: ['rate<0.05'],
        http_req_duration: ['p(95)<1000'],
    },

    tags: {
        scenario: 'failover',
    },
};

const BASE_URL = 'http://localhost:8080';

const endpoints = [
    '/api/vlasnici',
    '/api/ljubimci',
    '/api/veterinari',
    '/api/pregledi',
    '/api/terapije',
];

export default function () {
    const endpoint = endpoints[Math.floor(Math.random() * endpoints.length)];

    const response = http.get(`${BASE_URL}${endpoint}`);

    check(response, {
        'zahtjev je uspješan': (r) => r.status === 200,
    });

    sleep(1);
}
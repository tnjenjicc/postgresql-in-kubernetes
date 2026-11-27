import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
    stages: [
        { duration: '1m', target: 5 },
        { duration: '1m', target: 20 },
        { duration: '1m', target: 5 },
        { duration: '1m', target: 25 },
        { duration: '1m', target: 5 },
        { duration: '1m', target: 30 },
        { duration: '1m', target: 5 },
        { duration: '1m', target: 0 },
    ],

    thresholds: {
        http_req_failed: ['rate<0.01'],
        http_req_duration: ['p(95)<500'],
    },

    tags: {
        scenario: 'wave',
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
        'status je 200': (r) => r.status === 200,
    });

    sleep(1);
}
'use strict';

const form = document.querySelector('form');
const input = document.getElementById('text');
const service = document.getElementById('service');
const meta = document.getElementById('meta');
const result = document.getElementById('result');
const waiting = result.textContent;

function showStatus(online) {
    service.textContent = online ? '服务正常' : '服务不可用';
    service.className = online ? 'up' : 'error';
}

async function checkStatus() {
    try {
        const response = await fetch('api/test/status', { cache: 'no-store' });
        showStatus(response.ok && (await response.json()).data === 'UP');
    } catch {
        showStatus(false);
    }
}

input.addEventListener('input', () => input.setCustomValidity(''));

form.addEventListener('reset', event => {
    event.preventDefault();
    input.value = '';
    input.setCustomValidity('');
    meta.textContent = '';
    result.textContent = waiting;
    input.focus();
});

form.addEventListener('submit', async event => {
    event.preventDefault();
    if (!input.value.trim()) {
        input.setCustomValidity('测试内容不能为空');
        input.reportValidity();
        return;
    }

    const buttons = form.querySelectorAll('button');
    buttons.forEach(button => button.disabled = true);
    meta.textContent = '';
    result.textContent = '请求中…';
    const start = performance.now();
    const controller = new AbortController();
    const timeout = setTimeout(() => controller.abort(), 10000);
    try {
        const response = await fetch(form.action, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ text: input.value }),
            signal: controller.signal
        });
        const body = await response.json();
        const elapsed = Math.round(performance.now() - start);
        meta.textContent = 'HTTP ' + response.status + ' · ' + elapsed + ' ms';
        meta.className = response.ok ? 'up' : 'error';
        result.textContent = JSON.stringify(body, null, 2);
        showStatus(response.status < 500);
    } catch (error) {
        showStatus(false);
        result.textContent = error.name === 'AbortError' ? '请求超时，请重试。' : '请求失败，请检查服务和响应格式。';
    } finally {
        clearTimeout(timeout);
        buttons.forEach(button => button.disabled = false);
    }
});

checkStatus();

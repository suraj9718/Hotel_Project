import { test, expect } from '@playwright/test';

test('Load and Verify List Items', async ({ page }) => {

    await page.goto('/');

    const frame = page.frameLocator('iframe[title="Claude content"]');

    await frame.locator('[data-tab="timing"]').click();

    for (let i = 1; i <= 3; i++) {

        await frame.locator('[data-testid="load-more"]').click();

        await expect(frame.locator('[data-testid^="list-item-"]')).toHaveCount(i * 5);

    }

    const items = frame.locator('[data-testid^="list-item-"]');

    await expect(items).toHaveCount(15);

    const statuses = await frame.locator('[data-testid^="list-item-"] span.text-xs').allTextContents();

    expect(statuses.some(status => status.toLowerCase().includes('active'))).toBeTruthy();

    expect(statuses.some(status => status.toLowerCase().includes('pending'))).toBeTruthy();

});
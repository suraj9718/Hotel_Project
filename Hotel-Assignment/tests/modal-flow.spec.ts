import { test, expect } from '@playwright/test';

test('Modal Confirmation Flow', async ({ page }) => {

    await page.goto('/');

    const frame = page.frameLocator('iframe[title="Claude content"]');

    await frame.locator('[data-tab="responsive"]').click();

    await frame.locator('text=Open Modal').click();

    await frame.locator('text=Show Details').click();

    await frame.locator('text=Confirm').click();

    await expect(frame.locator('.modal')).toHaveCount(0);

    await expect(frame.locator('text=Result: confirmed')).toBeVisible();

});
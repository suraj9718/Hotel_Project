import { test, expect } from '@playwright/test';

test('Delayed Button Flow', async ({ page }) => {

    await page.goto('/');

    const frame = page.frameLocator('iframe[title="Claude content"]');

    await frame.locator('[data-tab="timing"]').click();

    await frame.locator('[data-testid="start-process"]').click();

    const confirmButton = frame.locator('[data-testid="confirm-button"]');

    await expect(confirmButton).toBeEnabled();

    await confirmButton.click();

    await expect(frame.locator('[data-testid="success-message"]')).toBeVisible();

});
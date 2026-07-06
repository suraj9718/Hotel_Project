import { test, expect } from '@playwright/test';

test('Dynamic ID Handling', async ({ page }) => {

    await page.goto('/');

    const frame = page.frameLocator('iframe[title="Claude content"]');

    await frame.locator('[data-tab="selectors"]').click();

    await frame.locator('[data-testid="regenerate-ids"]').click();

    await frame.locator('[data-name="Beta"]').click();

    await expect(frame.locator('text=Beta')).toBeVisible();

});
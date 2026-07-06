import { test, expect } from '@playwright/test';

test('Conditional Login Flow', async ({ page }) => {

    await page.goto('/');

    const frame = page.frameLocator('iframe[title="Claude content"]');

    await frame.locator('[data-tab="selectors"]').click();

    await frame.locator('[data-testid="login-admin"]').click();

    await expect(frame.locator('text=Admin Panel')).toBeVisible();

    await expect(frame.locator('text=Standard Panel')).toHaveCount(0);

    await frame.locator('text=Logout').click();

    await frame.locator('text=Standard User').click();

    await expect(frame.locator('text=Standard access level')).toBeVisible();

    await expect(frame.locator('text=Admin Panel')).toHaveCount(0);

});
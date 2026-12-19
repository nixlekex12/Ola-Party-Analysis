package com.huawei.hms.common;

import android.accounts.Account;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class AccountPicker {
    public static final String CHOOSE_ACCOUNT = "com.huawei.hms.common.account.CHOOSE_ACCOUNT";
    public static final int CUSTOM_THEME_ACCOUNT_CHIPS = 2;
    public static final int CUSTOM_THEME_GAMES = 1;
    public static final int CUSTOM_THEME_NONE = 0;
    public static final String EXTRA_ADD_ACCOUNT_AUTH_TOKEN_TYPE_STRING = "authTokenType";
    public static final String EXTRA_ADD_ACCOUNT_OPTIONS_BUNDLE = "addAccountOptions";
    public static final String EXTRA_ADD_ACCOUNT_REQUIRED_FEATURES_STRING_ARRAY = "addAccountRequiredFeatures";
    public static final String EXTRA_ALLOWABLE_ACCOUNTS_ARRAYLIST = "allowableAccounts";
    public static final String EXTRA_ALLOWABLE_ACCOUNT_TYPES_STRING_ARRAY = "allowableAccountTypes";
    public static final String EXTRA_ALWAYS_PROMPT_FOR_ACCOUNT = "alwaysPromptForAccount";
    public static final String EXTRA_DESCRIPTION_TEXT_OVERRIDE = "descriptionTextOverride";
    public static final String EXTRA_HOSTED_DOMAIN_FILTER = "hostedDomainFilter";
    public static final String EXTRA_IS_ACCOUNT_CHIPS_ACCOUNT_PICKER = "pickedFromAccountChips";
    public static final String EXTRA_OVERRIDE_CUSTOM_THEME = "overrideCustomTheme";
    public static final String EXTRA_OVERRIDE_THEME = "overrideTheme";
    public static final String EXTRA_REAL_CLIENT_PACKAGE = "realClientPackage";
    public static final String EXTRA_SELECTED_ACCOUNT = "selectedAccount";
    public static final String EXTRA_SET_HMS_CORE_ACCOUNT = "setHmsCoreAccount";
    private static final String HMS_PACKAGE = "com.huawei.hms";
    public static final int THEME_DEFAULT = 0;
    public static final int THEME_LIGHT = 1;

    private AccountPicker() {
    }

    public static Intent newChooseAccountIntent(Account r2, ArrayList<Account> r3, String[] r4, boolean r5, String r6, String r7, String[] r8, Bundle r9) {
        Intent r0 = new Intent();
        r0.setAction(CHOOSE_ACCOUNT);
        r0.setPackage("com.huawei.hms");
        r0.putExtra(EXTRA_ALLOWABLE_ACCOUNTS_ARRAYLIST, r3);
        r0.putExtra(EXTRA_ALLOWABLE_ACCOUNT_TYPES_STRING_ARRAY, r4);
        r0.putExtra(EXTRA_ADD_ACCOUNT_OPTIONS_BUNDLE, r9);
        r0.putExtra(EXTRA_SELECTED_ACCOUNT, r2);
        r0.putExtra(EXTRA_ALWAYS_PROMPT_FOR_ACCOUNT, r5);
        r0.putExtra(EXTRA_DESCRIPTION_TEXT_OVERRIDE, r6);
        r0.putExtra(EXTRA_ADD_ACCOUNT_AUTH_TOKEN_TYPE_STRING, r7);
        r0.putExtra(EXTRA_ADD_ACCOUNT_REQUIRED_FEATURES_STRING_ARRAY, r8);
        r0.putExtra(EXTRA_SET_HMS_CORE_ACCOUNT, false);
        r0.putExtra(EXTRA_OVERRIDE_THEME, 0);
        r0.putExtra(EXTRA_OVERRIDE_CUSTOM_THEME, 0);
        return r0;
    }
}

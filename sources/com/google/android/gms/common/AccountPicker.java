package com.google.android.gms.common;

import android.accounts.Account;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class AccountPicker {

    public static class AccountChooserOptions {

        @Nullable
        private Account zza;
        private boolean zzb;

        @Nullable
        private ArrayList zzc;

        @Nullable
        private ArrayList zzd;
        private boolean zze;

        @Nullable
        private String zzf;

        @Nullable
        private Bundle zzg;
        private boolean zzh;
        private int zzi;

        @Nullable
        private String zzj;
        private boolean zzk;

        @Nullable
        private zza zzl;

        @Nullable
        private String zzm;
        private boolean zzn;
        private boolean zzo;

        public static class Builder {

            @Nullable
            private Account zza;

            @Nullable
            private ArrayList zzb;

            @Nullable
            private ArrayList zzc;
            private boolean zzd;

            @Nullable
            private String zze;

            @Nullable
            private Bundle zzf;

            public Builder() {
            }

            @NonNull
            public AccountChooserOptions build() {
                Preconditions.checkArgument(true, "We only support hostedDomain filter for account chip styled account picker");
                Preconditions.checkArgument(true, "Consent is only valid for account chip styled account picker");
                AccountChooserOptions r0 = new AccountChooserOptions();
                AccountChooserOptions.zzj(r0, this.zzc);
                AccountChooserOptions.zzk(r0, this.zzb);
                AccountChooserOptions.zzl(r0, this.zzd);
                AccountChooserOptions.zzm(r0, null);
                AccountChooserOptions.zzp(r0, null);
                AccountChooserOptions.zzq(r0, this.zzf);
                AccountChooserOptions.zzs(r0, this.zza);
                AccountChooserOptions.zzt(r0, false);
                AccountChooserOptions.zzu(r0, false);
                AccountChooserOptions.zzr(r0, null);
                AccountChooserOptions.zzv(r0, 0);
                AccountChooserOptions.zzw(r0, this.zze);
                AccountChooserOptions.zzx(r0, false);
                AccountChooserOptions.zzn(r0, false);
                AccountChooserOptions.zzo(r0, false);
                return r0;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setAllowableAccounts(@Nullable List<Account> r2) {
                if (r2 != null) goto L4;
                ArrayList r3 = null;
            L5:
                this.zzb = r3;
                return this;
            L4:
                r3 = new ArrayList(r2);
                goto L5
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setAllowableAccountsTypes(@Nullable List<String> r2) {
                if (r2 != null) goto L4;
                ArrayList r3 = null;
            L5:
                this.zzc = r3;
                return this;
            L4:
                r3 = new ArrayList(r2);
                goto L5
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setAlwaysShowAccountPicker(boolean r1) {
                this.zzd = r1;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setOptionsForAddingAccount(@Nullable Bundle r1) {
                this.zzf = r1;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setSelectedAccount(@Nullable Account r1) {
                this.zza = r1;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setTitleOverrideText(@Nullable String r1) {
                this.zze = r1;
                return this;
            }
        }

        public AccountChooserOptions() {
        }

        static /* bridge */ /* synthetic */ boolean zzA(AccountChooserOptions r0) {
            boolean r1 = r0.zzo;
            return false;
        }

        static /* bridge */ /* synthetic */ boolean zzB(AccountChooserOptions r0) {
            boolean r1 = r0.zzb;
            return false;
        }

        static /* bridge */ /* synthetic */ boolean zzC(AccountChooserOptions r0) {
            boolean r1 = r0.zzh;
            return false;
        }

        static /* bridge */ /* synthetic */ boolean zzD(AccountChooserOptions r0) {
            boolean r1 = r0.zzk;
            return false;
        }

        static /* bridge */ /* synthetic */ int zza(AccountChooserOptions r0) {
            int r1 = r0.zzi;
            return 0;
        }

        static /* bridge */ /* synthetic */ Account zzb(AccountChooserOptions r0) {
            return r0.zza;
        }

        static /* bridge */ /* synthetic */ Bundle zzc(AccountChooserOptions r0) {
            return r0.zzg;
        }

        static /* bridge */ /* synthetic */ zza zzd(AccountChooserOptions r0) {
            zza r1 = r0.zzl;
            return null;
        }

        static /* bridge */ /* synthetic */ String zze(AccountChooserOptions r0) {
            String r1 = r0.zzj;
            return null;
        }

        static /* bridge */ /* synthetic */ String zzf(AccountChooserOptions r0) {
            String r1 = r0.zzm;
            return null;
        }

        static /* bridge */ /* synthetic */ String zzg(AccountChooserOptions r0) {
            return r0.zzf;
        }

        static /* bridge */ /* synthetic */ ArrayList zzh(AccountChooserOptions r0) {
            return r0.zzd;
        }

        static /* bridge */ /* synthetic */ ArrayList zzi(AccountChooserOptions r0) {
            return r0.zzc;
        }

        static /* bridge */ /* synthetic */ void zzj(AccountChooserOptions r0, ArrayList r1) {
            r0.zzd = r1;
        }

        static /* bridge */ /* synthetic */ void zzk(AccountChooserOptions r0, ArrayList r1) {
            r0.zzc = r1;
        }

        static /* bridge */ /* synthetic */ void zzl(AccountChooserOptions r0, boolean r1) {
            r0.zze = r1;
        }

        static /* bridge */ /* synthetic */ void zzm(AccountChooserOptions r0, zza r1) {
            r0.zzl = null;
        }

        static /* bridge */ /* synthetic */ void zzn(AccountChooserOptions r0, boolean r1) {
            r0.zzn = false;
        }

        static /* bridge */ /* synthetic */ void zzo(AccountChooserOptions r0, boolean r1) {
            r0.zzo = false;
        }

        static /* bridge */ /* synthetic */ void zzp(AccountChooserOptions r0, String r1) {
            r0.zzj = null;
        }

        static /* bridge */ /* synthetic */ void zzq(AccountChooserOptions r0, Bundle r1) {
            r0.zzg = r1;
        }

        static /* bridge */ /* synthetic */ void zzr(AccountChooserOptions r0, String r1) {
            r0.zzm = null;
        }

        static /* bridge */ /* synthetic */ void zzs(AccountChooserOptions r0, Account r1) {
            r0.zza = r1;
        }

        static /* bridge */ /* synthetic */ void zzt(AccountChooserOptions r0, boolean r1) {
            r0.zzb = false;
        }

        static /* bridge */ /* synthetic */ void zzu(AccountChooserOptions r0, boolean r1) {
            r0.zzh = false;
        }

        static /* bridge */ /* synthetic */ void zzv(AccountChooserOptions r0, int r1) {
            r0.zzi = 0;
        }

        static /* bridge */ /* synthetic */ void zzw(AccountChooserOptions r0, String r1) {
            r0.zzf = r1;
        }

        static /* bridge */ /* synthetic */ void zzx(AccountChooserOptions r0, boolean r1) {
            r0.zzk = false;
        }

        static /* bridge */ /* synthetic */ boolean zzy(AccountChooserOptions r0) {
            return r0.zze;
        }

        static /* bridge */ /* synthetic */ boolean zzz(AccountChooserOptions r0) {
            boolean r1 = r0.zzn;
            return false;
        }
    }

    private AccountPicker() {
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @Deprecated
    public static Intent newChooseAccountIntent(@Nullable Account r3, @Nullable ArrayList<Account> r4, @Nullable String[] r5, boolean r6, @Nullable String r7, @Nullable String r8, @Nullable String[] r9, @Nullable Bundle r10) {
        Intent r0 = new Intent();
        Preconditions.checkArgument(true, "We only support hostedDomain filter for account chip styled account picker");
        r0.setAction("com.google.android.gms.common.account.CHOOSE_ACCOUNT");
        r0.setPackage("com.google.android.gms");
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_ALLOWABLE_ACCOUNTS_ARRAYLIST, r4);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_ALLOWABLE_ACCOUNT_TYPES_STRING_ARRAY, r5);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_ADD_ACCOUNT_OPTIONS_BUNDLE, r10);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_SELECTED_ACCOUNT, r3);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_ALWAYS_PROMPT_FOR_ACCOUNT, r6);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_DESCRIPTION_TEXT_OVERRIDE, r7);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_ADD_ACCOUNT_AUTH_TOKEN_TYPE_STRING, r8);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_ADD_ACCOUNT_REQUIRED_FEATURES_STRING_ARRAY, r9);
        r0.putExtra("setGmsCoreAccount", false);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_OVERRIDE_THEME, 0);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_OVERRIDE_CUSTOM_THEME, 0);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_HOSTED_DOMAIN_FILTER, null);
        return r0;
    }

    @NonNull
    public static Intent newChooseAccountIntent(@NonNull AccountChooserOptions r4) {
        Intent r0 = new Intent();
        AccountChooserOptions.zzD(r4);
        AccountChooserOptions.zze(r4);
        Preconditions.checkArgument(true, "We only support hostedDomain filter for account chip styled account picker");
        AccountChooserOptions.zzd(r4);
        Preconditions.checkArgument(true, "Consent is only valid for account chip styled account picker");
        AccountChooserOptions.zzB(r4);
        Preconditions.checkArgument(true, "Making the selected account non-clickable is only supported for the THEME_DAY_NIGHT_GOOGLE_MATERIAL2, THEME_LIGHT_GOOGLE_MATERIAL3, THEME_DARK_GOOGLE_MATERIAL3 or THEME_DAY_NIGHT_GOOGLE_MATERIAL3 themes");
        AccountChooserOptions.zzD(r4);
        r0.setAction("com.google.android.gms.common.account.CHOOSE_ACCOUNT");
        r0.setPackage("com.google.android.gms");
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_ALLOWABLE_ACCOUNTS_ARRAYLIST, AccountChooserOptions.zzi(r4));
        if (AccountChooserOptions.zzh(r4) == null) goto L5;
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_ALLOWABLE_ACCOUNT_TYPES_STRING_ARRAY, (String[]) AccountChooserOptions.zzh(r4).toArray(new String[0]));
    L5:
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_ADD_ACCOUNT_OPTIONS_BUNDLE, AccountChooserOptions.zzc(r4));
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_SELECTED_ACCOUNT, AccountChooserOptions.zzb(r4));
        AccountChooserOptions.zzB(r4);
        r0.putExtra("selectedAccountIsNotClickable", false);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_ALWAYS_PROMPT_FOR_ACCOUNT, AccountChooserOptions.zzy(r4));
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_DESCRIPTION_TEXT_OVERRIDE, AccountChooserOptions.zzg(r4));
        AccountChooserOptions.zzC(r4);
        r0.putExtra("setGmsCoreAccount", false);
        AccountChooserOptions.zzf(r4);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_REAL_CLIENT_PACKAGE, null);
        AccountChooserOptions.zza(r4);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_OVERRIDE_THEME, 0);
        AccountChooserOptions.zzD(r4);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_OVERRIDE_CUSTOM_THEME, 0);
        AccountChooserOptions.zze(r4);
        r0.putExtra(com.huawei.hms.common.AccountPicker.EXTRA_HOSTED_DOMAIN_FILTER, null);
        Bundle r1 = new Bundle();
        AccountChooserOptions.zzD(r4);
        AccountChooserOptions.zzd(r4);
        AccountChooserOptions.zzz(r4);
        AccountChooserOptions.zzA(r4);
        if (r1.isEmpty() == true) goto L8;
        r0.putExtra("first_party_options_bundle", r1);
    L8:
        return r0;
    }
}

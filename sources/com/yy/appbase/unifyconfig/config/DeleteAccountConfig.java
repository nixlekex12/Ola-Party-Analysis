package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class DeleteAccountConfig extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private DeleteAccountData configData;

    public static final enum EntryPage extends Enum<EntryPage> {
        private static final /* synthetic */ EntryPage[] $VALUES = null;
        public static final EntryPage PERSONAL_SECURITY_SETTING = null;
        public static final EntryPage SECURITY_CENTER = null;
        private final int value;

        private static final /* synthetic */ EntryPage[] $values() {
            return new EntryPage[]{SECURITY_CENTER, PERSONAL_SECURITY_SETTING};
        }

        static {
            SECURITY_CENTER = new EntryPage("SECURITY_CENTER", 0, 0);
            PERSONAL_SECURITY_SETTING = new EntryPage("PERSONAL_SECURITY_SETTING", 1, 1);
            $VALUES = $values();
        }

        private EntryPage(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static EntryPage valueOf(String r1) {
            return (EntryPage) Enum.valueOf(EntryPage.class, r1);
        }

        public static EntryPage[] values() {
            return (EntryPage[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final EntryPage a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEL_ACCOUNT_CONFIG);
            if (r0 == null) goto L14;
            if ((r0 instanceof DeleteAccountConfig) == false) goto L14;
            int r1 = ((DeleteAccountConfig) r0).getConfigData().getEntryPage();
            EntryPage r2 = EntryPage.SECURITY_CENTER;
            if (r1 == r2.getValue()) goto L16;
            EntryPage r3 = EntryPage.PERSONAL_SECURITY_SETTING;
            if (r1 == r3.getValue()) goto L12;
            return r2;
        L12:
            return r3;
        L16:
            return r2;
        L14:
            return EntryPage.SECURITY_CENTER;
        }

        public final boolean b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEL_ACCOUNT_CONFIG);
            if (r0 != null) goto L5;
            return true;
        L5:
            if ((r0 instanceof DeleteAccountConfig) == true) goto L7;
            return true;
        L7:
            return ((DeleteAccountConfig) r0).getConfigData().getShowEntry();
        }
    }

    static {
        Companion = new a(null);
    }

    public DeleteAccountConfig() {
        this.configData = new DeleteAccountData(false, 0, 3, null);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.DEL_ACCOUNT_CONFIG;
    }

    @NotNull
    public final DeleteAccountData getConfigData() {
        return this.configData;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l("DeleteAccountConfig", "parseConfig: " + r5, new Object[0]);
        if (r5 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L16;
        return;
    L16:
        Object r6 = com.yy.base.utils.json.a.j(r5, DeleteAccountData.class);     // Catch: Exception -> L13
        Intrinsics.checkNotNullExpressionValue(r6, "parseJsonObject(configs,…eAccountData::class.java)");     // Catch: Exception -> L13
        this.configData = (DeleteAccountData) r6;     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.d("DeleteAccountConfig", "parseConfig error: " + e, new Object[0]);
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r0 = false;
        goto L9
    }
}

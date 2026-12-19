package com.inmobi.media;

import android.content.ContentValues;
import com.inmobi.commons.core.configs.Config;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class v2 extends u1<Config> {

    public static final class a extends Lambda implements Function1<ContentValues, Long> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Long invoke(ContentValues r2) {
            ContentValues r3 = r2;
            Intrinsics.checkNotNullParameter(r3, "contentValues");
            if (r3.getAsString("config_value") != null) goto L6;
            return null;
        L6:
            return r3.getAsLong("update_ts");
        }
    }

    public v2() {
        super("config_db", "(account_id TEXT NOT NULL,config_value TEXT NOT NULL,config_type TEXT NOT NULL,update_ts INTEGER DEFAULT 0,UNIQUE(account_id,config_type))");
    }

    public final long a(@NotNull String r10, @Nullable String r11) {
        Intrinsics.checkNotNullParameter(r10, "type");
        String[] r4 = b(r10, r11);
        a r12 = a.a;
        Intrinsics.checkNotNullParameter(r12, "transform");
        Long r13 = null;
        List<ContentValues> r0 = o3.b(this.a, null, "account_id=? AND config_type=?", r4, null, null, null, null);     // Catch: Exception -> L7
        if ((!r0.isEmpty()) == false) goto L8;
        r13 = r12.invoke(r0.get(0));     // Catch: Exception -> L7
    L8:
        Long r14 = r13;
        if (r14 != null) goto L11;
        long r15 = 0;
    L12:
        Intrinsics.checkNotNullExpressionValue("v2", "TAG");
        return r15;
    L11:
        r15 = r14.longValue();
    L7:
        Intrinsics.o("Exception while getting raw to table ", this.a);
        goto L8
    }

    @Override // com.inmobi.media.u1
    public Config a(ContentValues r9) {
        Intrinsics.checkNotNullParameter(r9, "contentValues");
        String r0 = r9.getAsString("config_value");
        if (r0 != null) goto L5;
        return null;
    L5:
        String r5 = r9.getAsString("account_id");
        Long r1 = r9.getAsLong("update_ts");
        Config.a r2 = Config.Companion;
        String r3 = r9.getAsString("config_type");
        Intrinsics.checkNotNullExpressionValue(r3, "contentValues.getAsString(COLUMN_CONFIG_TYPE)");
        JSONObject r4 = new JSONObject(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "lastUpdateTimeStamp");
        return r2.a(r3, r4, r5, r1.longValue());
    }

    @Override // com.inmobi.media.u1
    public ContentValues b(Config r4) {
        Config r5 = r4;
        Intrinsics.checkNotNullParameter(r5, "config");
        ContentValues r0 = new ContentValues();
        r0.put("account_id", r5.getAccountId$media_release());
        r0.put("config_value", r5.toJson().toString());
        r0.put("config_type", r5.getType());
        r0.put("update_ts", Long.valueOf(r5.getLastUpdateTimeStamp()));
        return r0;
    }

    public final String[] b(String r3, String r4) {
        return new String[]{r4, r3};
    }

    public final boolean c(@NotNull String r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r10, "type");
        Intrinsics.checkNotNullParameter(r11, "accountId");
        boolean r12 = !o3.b(this.a, null, "account_id=? AND config_type=?", b(r10, r11), null, null, null, null).isEmpty();
    L7:
        return !r12;
    L5:
        Intrinsics.o("Exception while getting raw to table ", this.a);
        r12 = false;
        goto L7
    }
}

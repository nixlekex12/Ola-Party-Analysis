package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.appbase.unifyconfig.config.data.ProfileLabelData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h9 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private List<? extends ProfileLabelData> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final ProfileLabel a(int r6) {
            if (r6 < 100000) goto L5;
            return null;
        L5:
            com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.PROFILE_LABEL);
            if ((r1 instanceof h9) == false) goto L18;
            Iterator<ProfileLabelData> r2 = ((h9) r1).a().iterator();
        L9:
            if (r2.hasNext() == false) goto L18;
            ProfileLabelData r3 = r2.next();
            if (r3.getItemsArray() == null) goto L9;
            Iterator<ProfileLabel> r4 = r3.getItemsArray().iterator();
        L14:
            if (r4.hasNext() == false) goto L9;
            ProfileLabel r5 = r4.next();
            if (r5.getItemId() != r6) goto L14;
            return r5;
        L18:
            return null;
        }
    }

    static {
        b = new a(null);
    }

    public h9() {
        this.a = new ArrayList();
    }

    @NotNull
    public final List<ProfileLabelData> a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.PROFILE_LABEL;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "configs");
        List<? extends ProfileLabelData> r3 = com.yy.base.utils.json.a.i(r2, ProfileLabelData.class);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "parseJsonList(configs, P…ileLabelData::class.java)");     // Catch: Exception -> L5
        this.a = r3;     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }
}

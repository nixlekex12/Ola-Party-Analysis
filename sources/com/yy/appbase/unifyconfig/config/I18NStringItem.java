package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
final class I18NStringItem {

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("values")
    @Nullable
    private final Map<String, String> values;

    /* JADX WARN: Multi-variable type inference failed */
    public I18NStringItem() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public I18NStringItem(@NotNull String r2, @Nullable Map<String, String> r3) {
        Intrinsics.checkNotNullParameter(r2, "id");
        this.id = r2;
        this.values = r3;
    }

    public /* synthetic */ I18NStringItem(String r1, Map r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = "";
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = null;
    L8:
        this(r1, r2);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Map<String, String> getValues() {
        return this.values;
    }
}

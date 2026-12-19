package com.inmobi.media;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public interface qc {
    @Nullable
    JSONObject a(int r1);

    void a(@NotNull JSONObject r1, int r2);

    void b(@NotNull va r1);

    void f();

    boolean g();

    @NotNull
    Map<Integer, JSONObject> getAllSafeArea();

    @Nullable
    Integer getNavBarType();

    void setCloseAssetArea(@NotNull JSONObject r1);

    void setNavBarTypeByInsets(int r1);
}

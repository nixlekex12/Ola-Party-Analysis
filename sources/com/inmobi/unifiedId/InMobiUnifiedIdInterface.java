package com.inmobi.unifiedId;

import androidx.annotation.UiThread;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface InMobiUnifiedIdInterface {

    @NotNull
    public static final a Companion = null;

    public static final class a {
        public static final /* synthetic */ a a = null;

        static {
            a = new a();
        }

        public a() {
        }
    }

    static {
        Companion = a.a;
    }

    @UiThread
    void onFetchCompleted(@Nullable JSONObject r1, @Nullable Error r2);
}

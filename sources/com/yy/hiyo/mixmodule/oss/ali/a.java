package com.yy.hiyo.mixmodule.oss.ali;

import androidx.annotation.Nullable;
import com.yy.base.utils.d1;
import net.ihago.oss.api.upload.AliTokenInfo;

/* JADX INFO: loaded from: classes8.dex */
class a {

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.oss.ali.a$a, reason: collision with other inner class name */
    public static class C2103a {
        public AliTokenInfo a;

        @Nullable
        public AliTokenInfo b;
        public long c;
        public long d;

        public C2103a() {
        }
    }

    static com.yy.hiyo.mixmodule.oss.a<C2103a> a() {
        if (d1.g("IS_USE_STS_V2", true) == false) goto L6;
        return new g();
    L6:
        return new d();
    }
}

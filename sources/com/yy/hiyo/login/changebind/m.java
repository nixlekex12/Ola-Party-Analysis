package com.yy.hiyo.login.changebind;

import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.uaasadmin.UploadParam;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class m {
    public static final /* synthetic */ String a(UploadParam r0) {
        return b(r0);
    }

    private static final String b(UploadParam r3) {
        return "UploadParam(" + r3.pic_id + ", " + r3.access_key_id + ", " + r3.access_key_secret + ", " + r3.security_token + ", " + r3.endpoint + ", " + r3.bucket + ", " + r3.file_path + ')';
    }
}

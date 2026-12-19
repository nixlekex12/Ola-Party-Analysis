package com.vk.sdk.dialogs;

import android.annotation.TargetApi;
import android.app.FragmentManager;
import com.vk.sdk.api.model.VKPhotoArray;
import com.vk.sdk.api.photo.VKUploadImage;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    String a;
    String b;
    VKUploadImage[] c;
    VKPhotoArray d;
    CharSequence e;
    a f;

    public interface a {
        void a(com.vk.sdk.api.c r1);

        void b(int r1);

        void c();
    }

    public d() {
    }

    public d a(VKUploadImage[] r1) {
        this.c = r1;
        return this;
    }

    public d b(String r1, String r2) {
        this.a = r1;
        this.b = r2;
        return this;
    }

    public d c(a r1) {
        this.f = r1;
        return this;
    }

    public d d(CharSequence r1) {
        this.e = r1;
        return this;
    }

    public d e(VKPhotoArray r1) {
        this.d = r1;
        return this;
    }

    @TargetApi(11)
    public void f(FragmentManager r2, String r3) {
        new e(this).show(r2, r3);
    }
}

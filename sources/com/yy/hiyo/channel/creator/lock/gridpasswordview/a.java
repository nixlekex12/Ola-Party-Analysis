package com.yy.hiyo.channel.creator.lock.gridpasswordview;

import android.text.method.PasswordTransformationMethod;
import android.view.View;

/* JADX INFO: loaded from: classes7.dex */
public class a extends PasswordTransformationMethod {
    String a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.lock.gridpasswordview.a$a, reason: collision with other inner class name */
    private class C1381a implements CharSequence {
        private CharSequence a;
        final /* synthetic */ a b;

        public C1381a(a r1, CharSequence r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.CharSequence
        public char charAt(int r2) {
            return this.b.a.charAt(0);
        }

        @Override // java.lang.CharSequence
        public int length() {
            return this.a.length();
        }

        @Override // java.lang.CharSequence
        public CharSequence subSequence(int r2, int r3) {
            return this.a.subSequence(r2, r3);
        }
    }

    public a(String r1) {
        this.a = r1;
    }

    @Override // android.text.method.PasswordTransformationMethod, android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence r1, View r2) {
        return new C1381a(this, r1);
    }
}

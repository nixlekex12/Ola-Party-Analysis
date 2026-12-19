package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.content.Context;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.AppCompatEditText;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class PasswordEditText extends AppCompatEditText {
    @JvmOverloads
    public PasswordEditText(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        setTransformationMethod(new PasswordTransformationMethod());
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(@Nullable KeyEvent r4) {
        com.yy.base.logger.m.l("AccountSecurity.PasswordPage", "dispatchKeyEvent: " + r4, new Object[0]);
        return super.dispatchKeyEvent(r4);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    @Nullable
    public InputConnection onCreateInputConnection(@NotNull EditorInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "outAttrs");
        InputConnection r3 = super.onCreateInputConnection(r2);
        if (r3 != null) goto L6;
        return null;
    L6:
        return new e(r3, this);
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r4, @Nullable KeyEvent r5) {
        com.yy.base.logger.m.l("AccountSecurity.PasswordPage", "onKeyDown: " + r4 + ", " + r5, new Object[0]);
        return super.onKeyDown(r4, r5);
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r4, @Nullable KeyEvent r5) {
        com.yy.base.logger.m.l("AccountSecurity.PasswordPage", "onKeyUp: " + r4 + ", " + r5, new Object[0]);
        return super.onKeyUp(r4, r5);
    }
}

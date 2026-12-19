package com.yy.hiyo.login.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.appcompat.widget.AppCompatImageView;
import com.yy.appbase.account.LoginTypeData;
import com.yy.base.utils.w0;
import com.yy.hiyo.login.bean.LoginSmallIconInfo;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes8.dex */
public class LoginSmallBtn extends AppCompatImageView implements a<LoginSmallIconInfo> {
    private LoginSmallIconInfo a;
    private Paint b;
    private boolean c;

    public LoginSmallBtn(Context r2) {
        super(r2);
        com.yy.weight.press.c.d(this, 0.5f, 0.9f);
    }

    public LoginSmallBtn(Context r1, AttributeSet r2) {
        super(r1, r2);
        com.yy.weight.press.c.d(this, 0.5f, 0.9f);
    }

    public LoginSmallBtn(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        com.yy.weight.press.c.d(this, 0.5f, 0.9f);
    }

    public static LoginSmallBtn e(Context r1, LoginTypeData r2) {
        LoginSmallBtn r0 = new LoginSmallBtn(r1);
        r0.setData(f.b(r2));
        if (r2.isVisible() == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        if (r2 != LoginTypeData.PHONE) goto L9;
        r0.setContentDescription("login with phone");
    L9:
        return r0;
    L5:
        r3 = 8;
        goto L6
    }

    public static ViewGroup.MarginLayoutParams f() {
        ViewGroup.MarginLayoutParams r0 = new ViewGroup.MarginLayoutParams(w0.d(40.0f), w0.d(40.0f));
        int r1 = w0.d(15.0f);
        r0.setMargins(r1, 0, r1, 0);
        return r0;
    }

    @Override // com.yy.hiyo.login.view.a
    public LoginSmallIconInfo getData() {
        return this.a;
    }

    @Override // com.yy.hiyo.login.view.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.login.bean.a getData() {
        return getData();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r6) {
        super.onDraw(r6);
        if (this.c == false) goto L6;
        r6.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (Math.max(getMeasuredWidth(), getMeasuredHeight()) / 2.0f) - this.b.getStrokeWidth(), this.b);
        return;
    }

    public void setData(@Nonnull LoginSmallIconInfo r4) {
        this.a = r4;
        if (r4.b != LoginTypeData.GOOGLE) goto L5;
        boolean r0 = true;
    L6:
        this.c = r0;
        if (r0 == false) goto L9;
        Paint r1 = new Paint();
        this.b = r1;
        r1.setAntiAlias(true);
        this.b.setColor(1892469964);
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setStrokeWidth(w0.d(1.0f));
    L9:
        setBackgroundResource(r4.a);
        return;
    L5:
        r0 = false;
        goto L6
    }

    public /* bridge */ /* synthetic */ void setData(@Nonnull com.yy.hiyo.login.bean.a r1) {
        setData((LoginSmallIconInfo) r1);
    }

    @Override // android.view.View
    @Keep
    public String toString() {
        return super.toString() + ", iconInfo " + this.a;
    }
}

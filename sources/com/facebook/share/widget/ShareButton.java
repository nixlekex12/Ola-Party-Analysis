package com.facebook.share.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.internal.CallbackManagerImpl;
import com.live.party.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ShareButton extends b {
    public ShareButton(Context r7, AttributeSet r8) {
        super(r7, r8, 0, "fb_share_button_create", "fb_share_button_did_tap");
    }

    public ShareButton(Context r7, AttributeSet r8, int r9) {
        super(r7, r8, r9, "fb_share_button_create", "fb_share_button_did_tap");
    }

    @Override // com.facebook.share.widget.b, com.facebook.k
    protected void c(Context r1, AttributeSet r2, int r3, int r4) {
        super.c(r1, r2, r3, r4);
        setCompoundDrawablesWithIntrinsicBounds(androidx.appcompat.content.res.a.b(getContext(), R.drawable.com_facebook_button_icon), null, null, null);
    }

    @Override // com.facebook.k
    protected int getDefaultRequestCode() {
        return CallbackManagerImpl.RequestCodeOffset.Share.toRequestCode();
    }

    @Override // com.facebook.k
    protected int getDefaultStyleResource() {
        return R.style.com_facebook_button_share;
    }

    @Override // com.facebook.share.widget.b
    protected ShareDialog getDialog() {
        if (getFragment() == null) goto L6;
        ShareDialog r0 = new ShareDialog(getFragment(), getRequestCode());
    L9:
        r0.m(getCallbackManager());
        return r0;
    L6:
        if (getNativeFragment() == null) goto L8;
        r0 = new ShareDialog(getNativeFragment(), getRequestCode());
        goto L9
    L8:
        r0 = new ShareDialog(getActivity(), getRequestCode());
        goto L9
    }
}

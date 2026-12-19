package com.facebook.share.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.internal.CallbackManagerImpl;
import com.live.party.R;

/* JADX INFO: loaded from: classes2.dex */
public final class SendButton extends b {
    public SendButton(Context r7, AttributeSet r8) {
        super(r7, r8, 0, "fb_send_button_create", "fb_send_button_did_tap");
    }

    public SendButton(Context r7, AttributeSet r8, int r9) {
        super(r7, r8, r9, "fb_send_button_create", "fb_send_button_did_tap");
    }

    @Override // com.facebook.k
    protected int getDefaultRequestCode() {
        return CallbackManagerImpl.RequestCodeOffset.Message.toRequestCode();
    }

    @Override // com.facebook.k
    protected int getDefaultStyleResource() {
        return R.style.com_facebook_button_send;
    }

    @Override // com.facebook.share.widget.b
    protected ShareDialog getDialog() {
        if (getFragment() == null) goto L6;
        a r0 = new a(getFragment(), getRequestCode());
    L9:
        r0.m(getCallbackManager());
        return r0;
    L6:
        if (getNativeFragment() == null) goto L8;
        r0 = new a(getNativeFragment(), getRequestCode());
        goto L9
    L8:
        r0 = new a(getActivity(), getRequestCode());
        goto L9
    }
}

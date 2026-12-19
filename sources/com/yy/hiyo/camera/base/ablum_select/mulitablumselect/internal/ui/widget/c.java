package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.live.party.R;

/* JADX INFO: loaded from: classes6.dex */
public class c extends androidx.fragment.app.c {

    class a implements DialogInterface.OnClickListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r1, int r2) {
            r1.dismiss();
        }
    }

    public c() {
    }

    public static c a(String r3, String r4) {
        c r0 = new c();
        Bundle r1 = new Bundle();
        r1.putString("extra_title", r3);
        r1.putString("extra_message", r4);
        r0.setArguments(r1);
        return r0;
    }

    @Override // androidx.fragment.app.c
    @NonNull
    public Dialog onCreateDialog(Bundle r4) {
        String r5 = getArguments().getString("extra_title");
        String r0 = getArguments().getString("extra_message");
        androidx.appcompat.app.b.a r1 = new androidx.appcompat.app.b.a(getActivity());
        if (TextUtils.isEmpty(r5) == true) goto L6;
        r1.setTitle(r5);
    L6:
        if (TextUtils.isEmpty(r0) == true) goto L8;
        r1.setMessage(r0);
    L8:
        r1.setPositiveButton(R.string.button_ok, new a(this));
        return r1.create();
    }
}

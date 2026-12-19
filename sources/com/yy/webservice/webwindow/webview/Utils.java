package com.yy.webservice.webwindow.webview;

import android.app.Activity;
import android.app.AlertDialog;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes10.dex */
public class Utils {

    public interface IAlertDialogCallBack {
        void onCancled();

        void onNegativeButtonClicked();

        void onNeutralButtonClicked();

        void onPositiveButtonClicked();
    }

    public Utils() {
    }

    public static void showAlertDialog(Activity r8, String r9, String r10, String r11, String r12, IAlertDialogCallBack r13) {
        showAlertDialog(r8, r9, r10, r11, null, r12, true, r13);
    }

    public static void showAlertDialog(Activity r1, String r2, String r3, String r4, String r5, String r6, boolean r7, final IAlertDialogCallBack r8) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (r2 != null) goto L7;
        r2 = "";
    L7:
        if (r3 != null) goto L9;
        r3 = "";
    L9:
        AlertDialog.Builder r0 = new AlertDialog.Builder(r1);
        r0.setTitle(r2);
        r0.setMessage(r3);
        r0.setCancelable(r7);
        if (r4 == null) goto L13;
        r0.setPositiveButton(r4, new AnonymousClass1(r8));
    L13:
        if (p1.E(r5) == true) goto L15;
        r0.setNeutralButton(r5, new AnonymousClass2(r8));
    L15:
        if (r6 == null) goto L17;
        r0.setNegativeButton(r6, new AnonymousClass3(r8));
    L17:
        r0.setOnCancelListener(new AnonymousClass4(r8));
        r0.create().show();
    }
}

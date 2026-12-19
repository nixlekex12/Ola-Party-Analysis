package com.huawei.hms.api;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Fragment;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.activity.EnableServiceActivity;
import com.huawei.hms.activity.ForegroundIntentBuilder;
import com.huawei.hms.activity.internal.BusResponseCallback;
import com.huawei.hms.activity.internal.BusResponseResult;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.common.ErrorDialogFragment;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.api.AvailabilityException;
import com.huawei.hms.common.api.HuaweiApiCallable;
import com.huawei.hms.common.internal.ConnectionErrorMessages;
import com.huawei.hms.common.internal.DialogRedirect;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.note.AppSpoofResolution;
import com.huawei.hms.update.note.DoNothingResolution;
import com.huawei.hms.update.note.NotInstalledHmsResolution;
import com.huawei.hms.update.ui.NotInstalledHmsDialogHelper;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.Util;

/* JADX INFO: loaded from: classes4.dex */
final class b extends HuaweiApiAvailability {
    private static final b a = null;

    class a implements BusResponseCallback {
        final /* synthetic */ TaskCompletionSource[] a;

        a(b r1, TaskCompletionSource[] r2) {
            this.a = r2;
        }

        @Override // com.huawei.hms.activity.internal.BusResponseCallback
        public BusResponseResult innerError(Activity r2, int r3, String r4) {
            HMSLog.e("HuaweiApiAvailabilityImpl", "Test foreground bus error: resultCode " + r3 + ", errMessage" + r4);
            this.a[0].setException(new AvailabilityException());
            return null;
        }

        @Override // com.huawei.hms.activity.internal.BusResponseCallback
        public BusResponseResult succeedReturn(Activity r2, int r3, Intent r4) {
            HMSLog.i("HuaweiApiAvailabilityImpl", "Test foreground bus success: resultCode " + r3 + ", data" + r4);
            return null;
        }
    }

    static {
        a = new b();
    }

    private b() {
    }

    private static Dialog a(Activity r2, int r3, DialogRedirect r4, DialogInterface.OnCancelListener r5) {
        if (r3 != 0) goto L5;
        return null;
    L5:
        AlertDialog.Builder r0 = new AlertDialog.Builder(r2, NotInstalledHmsDialogHelper.getDialogThemeId(r2));
        r0.setMessage(ConnectionErrorMessages.getErrorMessage(r2, r3));
        if (r5 == null) goto L8;
        r0.setOnCancelListener(r5);
    L8:
        r0.setPositiveButton(ConnectionErrorMessages.getErrorDialogButtonMessage(r2, r3), r4);
        String r6 = ConnectionErrorMessages.getErrorTitle(r2, r3);
        if (r6 == null) goto L12;
        r0.setTitle(r6);
    L12:
        return r0.create();
    }

    private Intent a(Activity r3, int r4) {
        HMSLog.i("HuaweiApiAvailabilityImpl", "getErrorResolutionIntent, errorCode: " + r4);
        if (r4 != 1) goto L5;
    L16:
        Class r5 = DoNothingResolution.class;
    L18:
        return BridgeActivity.getIntentStartBridgeActivity(r3, r5.getName());
    L5:
        if (r4 == 2) goto L16;
        if (r4 != 6) goto L9;
        r5 = BindingFailedResolution.class;
        goto L18
    L9:
        if (r4 == 9) goto L12;
    L14:
        return null;
    L12:
        if (Util.isAvailableLibExist(r3) == false) goto L14;
        r5 = AppSpoofResolution.class;
        goto L18
    }

    private static Intent a(Activity r0, String r1) {
        return BridgeActivity.getIntentStartBridgeActivity(r0, r1);
    }

    private static Intent a(Context r0, String r1) {
        return BridgeActivity.getIntentStartBridgeActivity(r0, r1);
    }

    private static void a(Activity r1, Dialog r2, String r3, DialogInterface.OnCancelListener r4) {
        Checker.checkNonNull(r1, "activity must not be null.");
        ErrorDialogFragment.newInstance(r2, r4).show(r1.getFragmentManager(), r3);
    }

    private void a(Object r3) throws AvailabilityException {
        AvailabilityException r0 = new AvailabilityException();
        if ((r3 instanceof HuaweiApi) == false) goto L5;
        ConnectionResult r4 = r0.getConnectionResult((HuaweiApi) r3);
    L7:
        if (r4.getErrorCode() != 0) goto L9;
        return;
    L9:
        HMSLog.i("HuaweiApiAvailabilityImpl", "The service is unavailable: " + r0.getMessage());
        throw r0;
    L5:
        r4 = r0.getConnectionResult((HuaweiApiCallable) r3);
        goto L7
    }

    public static b getInstance() {
        return a;
    }

    public Intent a(Context r3, int r4) {
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter getResolveErrorIntent, errorCode: " + r4);
        if (r4 != 1) goto L5;
    L16:
        Class r5 = NotInstalledHmsResolution.class;
    L18:
        return a(r3, r5.getName());
    L5:
        if (r4 == 2) goto L16;
        if (r4 != 6) goto L9;
        r5 = BindingFailedResolution.class;
        goto L18
    L9:
        if (r4 == 9) goto L12;
    L14:
        return null;
    L12:
        if (Util.isAvailableLibExist(r3) == false) goto L14;
        r5 = AppSpoofResolution.class;
        goto L18
    }

    public PendingIntent b(Context r3, int r4) {
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter getResolveErrorPendingIntent, errorCode: " + r4);
        Intent r5 = a(r3, r4);
        if (r5 != null) goto L7;
        return null;
    L7:
        return PendingIntent.getActivity(r3, 0, r5, 67108864);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public Task<Void> checkApiAccessible(HuaweiApi<?> r4, HuaweiApi<?>... r5) {
        Task<Void> r0 = new TaskCompletionSource().getTask();
        if (r4 != null) goto L14;
    L7:
        if (r5 == null) goto L13;
        int r6 = r5.length;     // Catch: AvailabilityException -> L5
        int r1 = 0;
    L9:
        if (r1 >= r6) goto L13;
        a(r5[r1]);     // Catch: AvailabilityException -> L5
        r1 = r1 + 1;
    L5:
        e = move-exception;
        HMSLog.i("HuaweiApiAvailabilityImpl", "checkApi has AvailabilityException " + e.getMessage());
    L13:
        return r0;
    L14:
        a(r4);     // Catch: AvailabilityException -> L5
        goto L7
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public Task<Void> checkApiAccessible(HuaweiApiCallable r4, HuaweiApiCallable... r5) {
        Task<Void> r0 = new TaskCompletionSource().getTask();
        if (r4 != null) goto L14;
    L7:
        if (r5 == null) goto L13;
        int r6 = r5.length;     // Catch: AvailabilityException -> L5
        int r1 = 0;
    L9:
        if (r1 >= r6) goto L13;
        a(r5[r1]);     // Catch: AvailabilityException -> L5
        r1 = r1 + 1;
    L5:
        e = move-exception;
        HMSLog.i("HuaweiApiAvailabilityImpl", "HuaweiApiCallable checkApi has AvailabilityException " + e.getMessage());
    L13:
        return r0;
    L14:
        a(r4);     // Catch: AvailabilityException -> L5
        goto L7
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public PendingIntent getErrPendingIntent(Context r3, int r4, int r5) {
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter getResolveErrorPendingIntent, errorCode: " + r4 + " requestCode: " + r5);
        Intent r6 = a(r3, r4);
        if (r6 != null) goto L7;
        return null;
    L7:
        return PendingIntent.getActivity(r3, r5, r6, 67108864);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public PendingIntent getErrPendingIntent(Context r1, ConnectionResult r2) {
        Preconditions.checkNotNull(r1);
        Preconditions.checkNotNull(r2);
        return b(r1, r2.getErrorCode());
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public Dialog getErrorDialog(Activity r3, int r4, int r5) {
        Checker.checkNonNull(r3, "activity must not be null.");
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter getErrorDialog, errorCode: " + r4);
        return getErrorDialog(r3, r4, r5, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public Dialog getErrorDialog(Activity r3, int r4, int r5, DialogInterface.OnCancelListener r6) {
        Checker.checkNonNull(r3, "activity must not be null.");
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter getErrorDialog, errorCode: " + r4);
        return a(r3, r4, DialogRedirect.getInstance(r3, a(r3, r4), r5), r6);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public String getErrorString(int r3) {
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter getErrorString, errorCode: " + r3);
        return ConnectionResult.getErrorString(r3);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public Task<Void> getHuaweiServicesReady(Activity r7) {
        Preconditions.checkNotNull(r7);
        TaskCompletionSource r1 = new TaskCompletionSource();
        TaskCompletionSource[] r0 = {r1};
        Task<Void> r2 = r1.getTask();
        int r3 = isHuaweiMobileServicesAvailable(r7.getApplicationContext(), 30000000);
        Intent r4 = getResolveErrorIntent(r7, r3);
        Intent r5 = BridgeActivity.getIntentStartBridgeActivity(r7, ResolutionDelegate.class.getName());
        if (r4 == null) goto L6;
        ForegroundIntentBuilder.registerResponseCallback(ResolutionDelegate.CALLBACK_METHOD, new a(this, r0));
        Bundle r6 = new Bundle();
        r6.putParcelable(CommonCode.MapKey.HAS_RESOLUTION, r4);
        r5.putExtras(r6);
        r7.startActivity(r5);
    L12:
        return r2;
    L6:
        if (r3 != 3) goto L9;
        Intent r8 = new Intent();
        r8.setClass(r7, EnableServiceActivity.class);
        r7.startActivity(r8);
        goto L12
    L9:
        if (r3 != 0) goto L11;
        HMSLog.i("HuaweiApiAvailabilityImpl", "The HMS service is available.");
        goto L12
    L11:
        HMSLog.e("HuaweiApiAvailabilityImpl", "Framework can not solve the availability problem.");
        r0[0].setException(new AvailabilityException());
        goto L12
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public Intent getResolveErrorIntent(Activity r3, int r4) {
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter getResolveErrorIntent, errorCode: " + r4);
        if (r4 != 1) goto L5;
    L16:
        Class r5 = NotInstalledHmsResolution.class;
    L18:
        return a(r3, r5.getName());
    L5:
        if (r4 == 2) goto L16;
        if (r4 != 6) goto L9;
        r5 = BindingFailedResolution.class;
        goto L18
    L9:
        if (r4 == 9) goto L12;
    L14:
        return null;
    L12:
        if (Util.isAvailableLibExist(r3) == false) goto L14;
        r5 = AppSpoofResolution.class;
        goto L18
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public PendingIntent getResolveErrorPendingIntent(Activity r3, int r4) {
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter getResolveErrorPendingIntent, errorCode: " + r4);
        Intent r5 = getResolveErrorIntent(r3, r4);
        if (r5 != null) goto L7;
        return null;
    L7:
        return PendingIntent.getActivity(r3, 0, r5, 67108864);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public int isHuaweiMobileNoticeAvailable(Context r3) {
        Checker.checkNonNull(r3, "context must not be null.");
        PackageManagerHelper.PackageStates r0 = new PackageManagerHelper(r3).getPackageStates(HMSPackageManager.getInstance(r3).getHMSPackageNameForMultiService());
        if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(r0) == false) goto L7;
        return 1;
    L7:
        if (HMSPackageManager.getInstance(r3).isApkUpdateNecessary(20600000) == false) goto L10;
        return 2;
    L10:
        return 0;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public int isHuaweiMobileServicesAvailable(Context r2) {
        Checker.checkNonNull(r2, "context must not be null.");
        return HuaweiMobileServicesUtil.isHuaweiMobileServicesAvailable(r2, HuaweiApiAvailability.getServicesVersionCode());
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public int isHuaweiMobileServicesAvailable(Context r2, int r3) {
        Checker.checkNonNull(r2, "context must not be null.");
        return HuaweiMobileServicesUtil.isHuaweiMobileServicesAvailable(r2, r3);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public boolean isUserResolvableError(int r2) {
        return isUserResolvableError(r2, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public boolean isUserResolvableError(int r3, PendingIntent r4) {
        if (r3 != 0) goto L6;
        return false;
    L6:
        if (r4 == null) goto L8;
        return true;
    L8:
        if (r3 != 1) goto L10;
    L16:
        return true;
    L10:
        if (r3 == 2) goto L16;
        if (r3 == 6) goto L16;
        if (r3 == 9) goto L16;
        return false;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public void popupErrNotification(Context r1, ConnectionResult r2) {
        Preconditions.checkNotNull(r1);
        Preconditions.checkNotNull(r2);
        showErrorNotification(r1, r2.getErrorCode());
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public void resolveError(Activity r2, int r3, int r4) {
        resolveError(r2, r3, r4, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public void resolveError(Activity r10, int r11, int r12, PendingIntent r13) {
        Checker.checkNonNull(r10, "activity must not be null.");
        if (r13 == null) goto L5;
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter resolveError, param pendingIntent is not null. and.errorCode: " + r11);
    L6:
        if (r13 == null) goto L14;
        HMSLog.i("HuaweiApiAvailabilityImpl", "In resolveError, start pendingIntent.errorCode: " + r11);
        r10.startIntentSenderForResult(r13.getIntentSender(), r12, null, 0, 0, 0);     // Catch: IntentSender.SendIntentException -> L10
        return;
    L10:
        HMSLog.e("HuaweiApiAvailabilityImpl", "Enter resolveError, start pendingIntent failed.errorCode: " + r11);
        return;
    L14:
        return;
    L5:
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter resolveError, param pendingIntent is  null. get pendingIntent from error code.and.errorCode: " + r11);
        r13 = getResolveErrorPendingIntent(r10, r11);
        goto L6
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public boolean showErrorDialogFragment(Activity r2, int r3, int r4) {
        return showErrorDialogFragment(r2, r3, r4, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public boolean showErrorDialogFragment(Activity r1, int r2, int r3, DialogInterface.OnCancelListener r4) {
        Dialog r5 = getErrorDialog(r1, r2, r3, r4);
        if (r5 != null) goto L6;
        return false;
    L6:
        a(r1, r5, HuaweiMobileServicesUtil.HMS_ERROR_DIALOG, r4);
        return true;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public boolean showErrorDialogFragment(Activity r1, int r2, Fragment r3, int r4, DialogInterface.OnCancelListener r5) {
        return showErrorDialogFragment(r1, r2, r4, r5);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public void showErrorNotification(Context r3, int r4) {
        Checker.checkNonNull(r3, "context must not be null.");
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter showErrorNotification, errorCode: " + r4);
        if ((r3 instanceof Activity) == true) goto L7;
        String r5 = "context not instanceof Activity";
    L5:
        HMSLog.i("HuaweiApiAvailabilityImpl", r5);
        return;
    L7:
        Dialog r6 = getErrorDialog((Activity) r3, r4, 0);
        if (r6 != null) goto L10;
        r5 = "showErrorNotification errorDialog can not be null";
        goto L5
    L10:
        r6.show();
    }
}

package com.yy.hiyo.camera.album.extensions;

import android.app.Activity;
import android.content.ContentProviderOperation;
import android.media.ExifInterface;
import com.live.party.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
final class ActivityKt$fixDateTaken$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $BATCH_SIZE;
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ Ref$BooleanRef $didUpdateFile;
    final /* synthetic */ com.yy.hiyo.camera.base.ablum.interfaces.c $mediumDao;
    final /* synthetic */ ArrayList<ContentProviderOperation> $operations;
    final /* synthetic */ ArrayList<String> $paths;
    final /* synthetic */ boolean $showToasts;
    final /* synthetic */ Activity $this_fixDateTaken;

    ActivityKt$fixDateTaken$1(ArrayList<String> r1, Activity r2, ArrayList<ContentProviderOperation> r3, int r4, com.yy.hiyo.camera.base.ablum.interfaces.c r5, Ref$BooleanRef r6, boolean r7, Function0<Unit> r8) {
        this.$paths = r1;
        this.$this_fixDateTaken = r2;
        this.$operations = r3;
        this.$BATCH_SIZE = r4;
        this.$mediumDao = r5;
        this.$didUpdateFile = r6;
        this.$showToasts = r7;
        this.$callback = r8;
        super(0);
    }

    public static /* synthetic */ void a(boolean r0, Activity r1, Ref$BooleanRef r2, Function0 r3) {
        invoke$lambda$1(r0, r1, r2, r3);
    }

    private static final void invoke$lambda$1(boolean r2, Activity r3, Ref$BooleanRef r4, Function0 r5) {
        Intrinsics.checkNotNullParameter(r3, "$this_fixDateTaken");
        Intrinsics.checkNotNullParameter(r4, "$didUpdateFile");
        if (r2 == true) goto L5;
    L9:
        if (r5 == null) goto L12;
        r5.invoke();
        return;
    L12:
        return;
    L5:
        if (r4.element == false) goto L7;
        int r6 = R.string.dates_fixed_successfully;
    L8:
        ContextKt.i0(r3, r6, 0, 2, null);
        goto L9
    L7:
        r6 = R.string.unknown_error_occurred;
        goto L8
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Iterator<String> r0 = this.$paths.iterator();
    L4:
        if (r0.hasNext() == false) goto L19;
        String r1 = r0.next();
        String r4 = new ExifInterface(r1).getAttribute("DateTimeOriginal");
        if (r4 != null) goto L10;
        r4 = new ExifInterface(r1).getAttribute("DateTime");
        if (r4 == null) goto L4;
    L10:
        String r5 = r4.substring(10, 11);
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String…ing(startIndex, endIndex)");
        if (Intrinsics.c(r5, "T") == false) goto L13;
        String r6 = "'T'";
    L14:
        String r7 = r4.substring(4, 5);
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String…ing(startIndex, endIndex)");
        long r8 = new SimpleDateFormat("yyyy" + r7 + "MM" + r7 + "dd" + r6 + "kk:mm:ss", Locale.getDefault()).parse(r4).getTime();
        Activity r9 = this.$this_fixDateTaken;
        Intrinsics.checkNotNullExpressionValue(r1, "path");
        ContentProviderOperation.Builder r10 = ContentProviderOperation.newUpdate(Context_storageKt.e(r9, r1));
        ArrayList<ContentProviderOperation> r11 = this.$operations;
        r10.withSelection("_data = ?", new String[]{r1});
        r10.withValue("datetaken", Long.valueOf(r8));
        r11.add(r10.build());
        if ((this.$operations.size() % this.$BATCH_SIZE) != 0) goto L17;
        this.$this_fixDateTaken.getContentResolver().applyBatch("media", this.$operations);
        this.$operations.clear();
    L17:
        this.$mediumDao.l(r1, r8);
        this.$didUpdateFile.element = true;
        goto L4
    L13:
        r6 = " ";
        goto L14
    L19:
        if (this.$this_fixDateTaken.getContentResolver().applyBatch("media", this.$operations).length != 0) goto L21;
        this.$didUpdateFile.element = false;
    L21:
        final Activity r2 = this.$this_fixDateTaken;
        final boolean r3 = this.$showToasts;
        final Ref$BooleanRef r12 = this.$didUpdateFile;
        final Function0<Unit> r13 = this.$callback;
        r2.runOnUiThread(new h(r3, r2, r12, r13));
    }
}

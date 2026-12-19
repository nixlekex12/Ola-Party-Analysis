package com.inmobi.media;

import android.content.ContentValues;
import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends u1<AdQualityResult> {

    @Nullable
    public a b;

    public interface a {
        void a();

        void b();
    }

    public d0() {
        super("ad_quality_db", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, image_location TEXT NOT NULL, sdk_model_result TEXT, beacon_url TEXT NOT NULL, extras TEXT)");
    }

    @Override // com.inmobi.media.u1
    public AdQualityResult a(ContentValues r8) {
        Intrinsics.checkNotNullParameter(r8, "contentValues");
        String r0 = r8.getAsString("image_location");
        String r1 = r8.getAsString("beacon_url");
        String r2 = r8.getAsString("sdk_model_result");
        String r3 = r8.getAsString("extras");
        if (r1 != null) goto L5;
    L8:
        boolean r6 = true;
    L9:
        if (r6 == false) goto L18;
        if (r0 != null) goto L12;
    L15:
        boolean r7 = true;
    L16:
        if (r7 == false) goto L18;
        String r9 = r8.getAsString("id");
        Intrinsics.checkNotNullExpressionValue(r9, "contentValues.getAsString(COLUMN_ID)");
        a("id=?", new String[]{r9});
        return null;
    L12:
        if (r0.length() == 0) goto L15;
        r7 = false;
    L18:
        Intrinsics.checkNotNullExpressionValue(r0, "imageLoc");
        Intrinsics.checkNotNullExpressionValue(r1, "beacon");
        return new AdQualityResult(r0, r2, r1, r3);
    L5:
        if (r1.length() == 0) goto L8;
        r6 = false;
        goto L9
    }

    public final void a(@NotNull AdQualityResult r4) {
        Intrinsics.checkNotNullParameter(r4, "result");
        Log.i("AdQualityDao", "de-queueing");
        a("image_location=?", new String[]{r4.getImageLocation()});
        a r5 = this.b;
        if (r5 == null) goto L7;
        Log.i("AdQualityDao", "sending callback - dequeue");
        r5.b();
        return;
    }

    @Override // com.inmobi.media.u1
    public ContentValues b(AdQualityResult r4) {
        AdQualityResult r5 = r4;
        Intrinsics.checkNotNullParameter(r5, "item");
        ContentValues r0 = new ContentValues();
        r0.put("image_location", r5.getImageLocation());
        String r1 = r5.getSdkModelResult();
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        r0.put("sdk_model_result", r1);
        r0.put("beacon_url", r5.getBeaconUrl());
        r0.put("extras", r5.getExtras());
        return r0;
    }
}

package com.snapchat.kit.sdk.creative.a;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.snapchat.kit.sdk.creative.media.SnapSticker;
import com.snapchat.kit.sdk.creative.models.SnapContent;
import com.snapchat.kit.sdk.creative.models.SnapLensContent;
import com.snapchat.kit.sdk.util.SnapUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    @NonNull
    private final SnapContent a;

    @NonNull
    private final String b;

    public a(@NonNull String r1, @NonNull SnapContent r2) {
        this.b = r1;
        this.a = r2;
    }

    @NonNull
    public Intent a(@NonNull Context r8) {
        Intent r0 = new Intent("android.intent.action.SEND");
        r0.setDataAndType(Uri.parse(String.format("snapchat://%s?link=%s", new Object[]{this.a.getDeeplinkUrlPath(), this.b})), this.a.getIntentType());
        Uri r1 = SnapUtils.getFileProviderUri(r8, this.a.getMediaFile());
        SnapSticker r2 = this.a.getSnapSticker();
        if (r2 == null) goto L13;
        Uri r6 = SnapUtils.getFileProviderUri(r8, r2.getStickerFile());
        r0.putExtra("sticker", r2.getJsonForm(r6, r8).toString());
        ArrayList<? extends Parcelable> r9 = new ArrayList();
        if (r1 == null) goto L7;
        r9.add(r1);
    L7:
        r9.add(r6);
        if (r9.size() <= 1) goto L11;
        r0.putParcelableArrayListExtra("android.intent.extra.STREAM", r9);
        r0.setAction("android.intent.action.SEND_MULTIPLE");
    L15:
        String r10 = this.a.getAttachmentUrl();
        if (TextUtils.isEmpty(r10) == true) goto L18;
        r0.putExtra("attachmentUrl", r10);
    L18:
        String r11 = this.a.getCaptionText();
        if (TextUtils.isEmpty(r11) == true) goto L21;
        r0.putExtra("captionText", r11);
    L21:
        SnapContent r12 = this.a;
        if ((r12 instanceof SnapLensContent) == false) goto L28;
        SnapLensContent r13 = (SnapLensContent) r12;
        String r3 = r13.getLensId();
        if (TextUtils.isEmpty(r3) == true) goto L28;
        r0.putExtra("lensId", r3);
        String r14 = r13.getSnapLensLaunchDataString();
        if (TextUtils.isEmpty(r14) == true) goto L28;
        r0.putExtra("lensLaunchData", r14);
    L28:
        return r0;
    L11:
        if (r9.isEmpty() == true) goto L15;
        r0.putExtra("android.intent.extra.STREAM", r9.get(0));
        goto L15
    L13:
        if (r1 == null) goto L15;
        r0.putExtra("android.intent.extra.STREAM", r1);
        goto L15
    }
}

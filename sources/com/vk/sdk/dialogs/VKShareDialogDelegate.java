package com.vk.sdk.dialogs;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.vk.sdk.VKSdk;
import com.vk.sdk.api.VKParameters;
import com.vk.sdk.api.VKRequest;
import com.vk.sdk.api.httpClient.VKAbstractOperation;
import com.vk.sdk.api.httpClient.VKHttpClient;
import com.vk.sdk.api.model.VKApiLink;
import com.vk.sdk.api.model.VKApiPhoto;
import com.vk.sdk.api.model.VKAttachments;
import com.vk.sdk.api.model.VKPhotoArray;
import com.vk.sdk.api.model.VKWallPostResult;
import com.vk.sdk.api.photo.VKUploadImage;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
class VKShareDialogDelegate {
    private EditText a;
    private Button b;
    private ProgressBar c;
    private LinearLayout d;
    private HorizontalScrollView e;
    private UploadingLink f;
    private VKUploadImage[] g;
    private VKPhotoArray h;
    private CharSequence i;
    private com.vk.sdk.dialogs.d.a j;
    private final f k;
    View.OnClickListener l;

    private static class UploadingLink implements Parcelable {
        public static final Parcelable.Creator<UploadingLink> CREATOR = null;
        public String linkTitle;
        public String linkUrl;

        static class a implements Parcelable.Creator<UploadingLink> {
            a() {
            }

            public UploadingLink a(Parcel r3) {
                return new UploadingLink(r3, null);
            }

            public UploadingLink[] b(int r1) {
                return new UploadingLink[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ UploadingLink createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ UploadingLink[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        private UploadingLink(Parcel r2) {
            this.linkTitle = r2.readString();
            this.linkUrl = r2.readString();
        }

        /* synthetic */ UploadingLink(Parcel r1, a r2) {
            this(r1);
        }

        public UploadingLink(String r1, String r2) {
            this.linkTitle = r1;
            this.linkUrl = r2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeString(this.linkTitle);
            r1.writeString(this.linkUrl);
        }
    }

    class a implements View.OnClickListener {
        final /* synthetic */ VKShareDialogDelegate a;

        a(VKShareDialogDelegate r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            VKShareDialogDelegate.a(this.a).dismissAllowingStateLoss();
        }
    }

    class b extends VKRequest.d {
        final /* synthetic */ VKShareDialogDelegate a;

        b(VKShareDialogDelegate r1) {
            this.a = r1;
        }

        @Override // com.vk.sdk.api.VKRequest.d
        public void b(com.vk.sdk.api.e r4) {
            Iterator<VKApiPhoto> r5 = ((VKPhotoArray) r4.d).iterator();
        L4:
            if (r5.hasNext() == false) goto L14;
            VKApiPhoto r0 = r5.next();
            char r2 = 'q';
            if (r0.src.getByType('q') != null) goto L7;
            r2 = 'p';
            if (r0.src.getByType('p') != null) goto L7;
            r2 = 'm';
            if (r0.src.getByType('m') == null) goto L4;
        L7:
            VKShareDialogDelegate.b(this.a, r0.src.getByType(r2));
            goto L4
        }

        @Override // com.vk.sdk.api.VKRequest.d
        public void c(com.vk.sdk.api.c r2) {
            if (VKShareDialogDelegate.c(this.a) == null) goto L6;
            VKShareDialogDelegate.c(this.a).a(r2);
            return;
        }
    }

    class c extends com.vk.sdk.api.httpClient.b.AbstractC0672b {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ VKShareDialogDelegate c;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                c r0 = this.a;
                VKShareDialogDelegate.d(r0.c, r0.a, r0.b + 1);
            }
        }

        c(VKShareDialogDelegate r1, String r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.vk.sdk.api.httpClient.VKAbstractOperation.c
        public /* bridge */ /* synthetic */ void a(VKAbstractOperation r1, Bitmap r2) {
            c((com.vk.sdk.api.httpClient.b) r1, r2);
        }

        @Override // com.vk.sdk.api.httpClient.VKAbstractOperation.c
        public /* bridge */ /* synthetic */ void b(VKAbstractOperation r1, com.vk.sdk.api.c r2) {
            d((com.vk.sdk.api.httpClient.b) r1, r2);
        }

        public void c(com.vk.sdk.api.httpClient.b r3, Bitmap r4) {
            if (r4 != null) goto L5;
            new Handler(Looper.getMainLooper()).postDelayed(new a(this), 1000);
            return;
        L5:
            VKShareDialogDelegate.e(this.c, r4);
        }

        public void d(com.vk.sdk.api.httpClient.b r1, com.vk.sdk.api.c r2) {
        }
    }

    class d extends VKRequest.d {
        final /* synthetic */ VKShareDialogDelegate a;

        d(VKShareDialogDelegate r1) {
            this.a = r1;
        }

        @Override // com.vk.sdk.api.VKRequest.d
        public void b(com.vk.sdk.api.e r3) {
            VKShareDialogDelegate.f(this.a, false);
            VKWallPostResult r4 = (VKWallPostResult) r3.d;
            if (VKShareDialogDelegate.c(this.a) == null) goto L5;
            VKShareDialogDelegate.c(this.a).b(r4.post_id);
        L5:
            VKShareDialogDelegate.a(this.a).dismissAllowingStateLoss();
        }

        @Override // com.vk.sdk.api.VKRequest.d
        public void c(com.vk.sdk.api.c r3) {
            VKShareDialogDelegate.f(this.a, false);
            if (VKShareDialogDelegate.c(this.a) == null) goto L6;
            VKShareDialogDelegate.c(this.a).a(r3);
            return;
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ VKShareDialogDelegate a;

        class a extends VKRequest.d {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // com.vk.sdk.api.VKRequest.d
            public void b(com.vk.sdk.api.e r2) {
                VKAttachments r0 = new VKAttachments((VKPhotoArray) r2.d);
                VKShareDialogDelegate.h(this.a.a, r0);
            }

            @Override // com.vk.sdk.api.VKRequest.d
            public void c(com.vk.sdk.api.c r3) {
                VKShareDialogDelegate.f(this.a.a, false);
                if (VKShareDialogDelegate.c(this.a.a) == null) goto L6;
                VKShareDialogDelegate.c(this.a.a).a(r3);
                return;
            }
        }

        e(VKShareDialogDelegate r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            VKShareDialogDelegate.f(this.a, true);
            if (VKShareDialogDelegate.g(this.a) != null) goto L5;
        L7:
            VKShareDialogDelegate.h(this.a, null);
            return;
        L5:
            if (VKSdk.getAccessToken() == null) goto L7;
            Long r6 = Long.valueOf(Long.parseLong(VKSdk.getAccessToken().c));
            new com.vk.sdk.api.photo.b(VKShareDialogDelegate.g(this.a), r6.longValue(), 0).k(new a(this));
        }
    }

    public interface f {
        void dismissAllowingStateLoss();

        Activity getActivity();

        Dialog getDialog();

        Resources getResources();
    }

    static {
    }

    public VKShareDialogDelegate(f r2) {
        this.l = new e(this);
        this.k = r2;
    }

    static /* synthetic */ f a(VKShareDialogDelegate r0) {
        return r0.k;
    }

    static /* synthetic */ void b(VKShareDialogDelegate r0, String r1) {
        r0.j(r1);
    }

    static /* synthetic */ com.vk.sdk.dialogs.d.a c(VKShareDialogDelegate r0) {
        return r0.j;
    }

    static /* synthetic */ void d(VKShareDialogDelegate r0, String r1, int r2) {
        r0.k(r1, r2);
    }

    static /* synthetic */ void e(VKShareDialogDelegate r0, Bitmap r1) {
        r0.i(r1);
    }

    static /* synthetic */ void f(VKShareDialogDelegate r0, boolean r1) {
        r0.t(r1);
    }

    static /* synthetic */ VKUploadImage[] g(VKShareDialogDelegate r0) {
        return r0.g;
    }

    static /* synthetic */ void h(VKShareDialogDelegate r0, VKAttachments r1) {
        r0.l(r1);
    }

    private void i(Bitmap r4) {
        if (this.k.getActivity() != null) goto L5;
        return;
    L5:
        Bitmap r5 = com.vk.sdk.e.b(r4, 100, 3);
        if (r5 != null) goto L8;
        return;
    L8:
        ImageView r0 = new ImageView(this.k.getActivity());
        r0.setImageBitmap(r5);
        r0.setAdjustViewBounds(true);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-2, -2);
        if (this.d.getChildCount() <= 0) goto L11;
        int r1 = 10;
    L12:
        r6.setMargins(r1, 0, 0, 0);
        this.d.addView(r0, r6);
        this.d.invalidate();
        this.e.invalidate();
        return;
    L11:
        r1 = 0;
        goto L12
    }

    private void j(String r2) {
        k(r2, 0);
    }

    private void k(String r3, int r4) {
        if (r4 <= 10) goto L5;
        return;
    L5:
        com.vk.sdk.api.httpClient.b r0 = new com.vk.sdk.api.httpClient.b(r3);
        r0.q(new c(this, r3, r4));
        VKHttpClient.c(r0);
    }

    private void l(VKAttachments r7) {
        if (r7 != null) goto L4;
        r7 = new VKAttachments();
    L4:
        VKPhotoArray r0 = this.h;
        if (r0 == null) goto L8;
        r7.addAll(r0);
    L8:
        if (this.f == null) goto L10;
        r7.add(new VKApiLink(this.f.linkUrl));
    L10:
        String r1 = this.a.getText().toString();
        Long r2 = Long.valueOf(Long.parseLong(VKSdk.getAccessToken().c));
        com.vk.sdk.api.a.c().e(VKParameters.from(new Object[]{"owner_id", r2, CrashHianalyticsData.MESSAGE, r1, "attachments", r7.toAttachmentsString()})).k(new d(this));
    }

    private void q() {
        ArrayList r0 = new ArrayList(this.h.size());
        Iterator<VKApiPhoto> r1 = this.h.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        VKApiPhoto r2 = r1.next();
        r0.add("" + r2.owner_id + '_' + r2.id);
        goto L4
    L6:
        new VKRequest("photos.getById", VKParameters.from(new Object[]{"photo_sizes", 1, "photos", com.vk.sdk.util.b.a(r0, ",")}), VKPhotoArray.class).k(new b(this));
    }

    private void t(boolean r3) {
        if (r3 == false) goto L5;
        this.b.setVisibility(8);
        this.c.setVisibility(0);
        this.a.setEnabled(false);
        this.d.setEnabled(false);
        return;
    L5:
        this.b.setVisibility(0);
        this.c.setVisibility(8);
        this.a.setEnabled(true);
        this.d.setEnabled(true);
    }

    public void m(DialogInterface r1) {
        com.vk.sdk.dialogs.d.a r2 = this.j;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    public Dialog n(Bundle r8) {
        Activity r0 = this.k.getActivity();
        View r1 = View.inflate(r0, R.layout.vk_share_dialog, null);
        r1.findViewById(R.id.close_btn).setOnClickListener(new a(this));
        this.b = (Button) r1.findViewById(R.id.sendButton);
        this.c = (ProgressBar) r1.findViewById(R.id.sendProgress);
        this.d = (LinearLayout) r1.findViewById(R.id.imagesContainer);
        this.a = (EditText) r1.findViewById(R.id.shareText);
        this.e = (HorizontalScrollView) r1.findViewById(R.id.imagesScrollView);
        LinearLayout r2 = (LinearLayout) r1.findViewById(R.id.attachmentLinkLayout);
        this.b.setOnClickListener(this.l);
        if (r8 == null) goto L5;
        this.a.setText(r8.getString("ShareText"));
        this.f = (UploadingLink) r8.getParcelable("ShareLink");
        this.g = (VKUploadImage[]) r8.getParcelableArray("ShareImages");
        this.h = (VKPhotoArray) r8.getParcelable("ShareUploadedImages");
    L8:
        this.d.removeAllViews();
        VKUploadImage[] r9 = this.g;
        if (r9 == null) goto L15;
        int r4 = r9.length;
        int r5 = 0;
    L11:
        if (r5 >= r4) goto L13;
        i(r9[r5].mImageData);
        r5 = r5 + 1;
        goto L11
    L13:
        this.d.setVisibility(0);
    L15:
        if (this.h == null) goto L18;
        q();
    L18:
        if (this.h != null) goto L23;
        if (this.g != null) goto L23;
        this.d.setVisibility(8);
    L23:
        if (this.f == null) goto L25;
        TextView r10 = (TextView) r2.findViewById(R.id.linkTitle);
        TextView r6 = (TextView) r2.findViewById(R.id.linkHost);
        r10.setText(this.f.linkTitle);
        r6.setText(com.vk.sdk.util.c.d(this.f.linkUrl));
        r2.setVisibility(0);
    L26:
        Dialog r11 = new Dialog(r0);
        r11.requestWindowFeature(1);
        r11.setContentView(r1);
        r11.setCancelable(true);
        return r11;
    L25:
        r2.setVisibility(8);
        goto L26
    L5:
        CharSequence r12 = this.i;
        if (r12 == null) goto L8;
        this.a.setText(r12);
        goto L8
    }

    public void o(Bundle r3) {
        r3.putString("ShareText", this.a.getText().toString());
        UploadingLink r0 = this.f;
        if (r0 == null) goto L5;
        r3.putParcelable("ShareLink", r0);
    L5:
        VKUploadImage[] r1 = this.g;
        if (r1 == null) goto L8;
        r3.putParcelableArray("ShareImages", r1);
    L8:
        VKPhotoArray r2 = this.h;
        if (r2 == null) goto L12;
        r3.putParcelable("ShareUploadedImages", r2);
        return;
    }

    public void p() {
        Display r0 = ((WindowManager) this.k.getActivity().getSystemService("window")).getDefaultDisplay();
        Point r1 = new Point();
        r0.getSize(r1);
        int r2 = r1.x - (this.k.getResources().getDimensionPixelSize(R.dimen.vk_share_dialog_view_padding) * 2);
        WindowManager.LayoutParams r3 = new WindowManager.LayoutParams();
        r3.copyFrom(this.k.getDialog().getWindow().getAttributes());
        r3.height = -2;
        r3.width = r2;
        this.k.getDialog().getWindow().setAttributes(r3);
    }

    public void r(VKUploadImage[] r1) {
        this.g = r1;
    }

    public void s(String r2, String r3) {
        this.f = new UploadingLink(r2, r3);
    }

    public void u(com.vk.sdk.dialogs.d.a r1) {
        this.j = r1;
    }

    public void v(CharSequence r1) {
        this.i = r1;
    }

    public void w(VKPhotoArray r1) {
        this.h = r1;
    }
}

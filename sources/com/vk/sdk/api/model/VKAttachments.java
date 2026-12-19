package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKAttachments extends VKList<VKApiAttachment> {
    public static Parcelable.Creator<VKAttachments> CREATOR;
    private final VKList.b<VKApiAttachment> parser;

    public static abstract class VKApiAttachment extends VKApiModel implements com.vk.sdk.api.model.a {
        public VKApiAttachment() {
        }

        public abstract /* synthetic */ int getId();

        public abstract String getType();

        public abstract CharSequence toAttachmentString();
    }

    class a implements VKList.b<VKApiAttachment> {
        final /* synthetic */ VKAttachments a;

        a(VKAttachments r1) {
            this.a = r1;
        }

        @Override // com.vk.sdk.api.model.VKList.b
        public /* bridge */ /* synthetic */ VKApiAttachment a(JSONObject r1) throws Exception {
            return b(r1);
        }

        public VKApiAttachment b(JSONObject r4) throws Exception {
            String r0 = r4.optString("type");
            if ("photo".equals(r0) == false) goto L7;
            return new VKApiPhoto().parse(r4.getJSONObject("photo"));
        L7:
            if ("video".equals(r0) == false) goto L11;
            return new VKApiVideo().parse(r4.getJSONObject("video"));
        L11:
            if ("audio".equals(r0) == false) goto L15;
            return new VKApiAudio().parse(r4.getJSONObject("audio"));
        L15:
            if ("doc".equals(r0) == false) goto L19;
            return new VKApiDocument().parse(r4.getJSONObject("doc"));
        L19:
            if ("wall".equals(r0) == false) goto L23;
            return new VKApiPost().parse(r4.getJSONObject("wall"));
        L23:
            if ("posted_photo".equals(r0) == false) goto L27;
            return new VKApiPostedPhoto().parse(r4.getJSONObject("posted_photo"));
        L27:
            if ("link".equals(r0) == false) goto L31;
            return new VKApiLink().parse(r4.getJSONObject("link"));
        L31:
            if ("note".equals(r0) == false) goto L35;
            return new VKApiNote().parse(r4.getJSONObject("note"));
        L35:
            if ("app".equals(r0) == false) goto L39;
            return new VKApiApplicationContent().parse(r4.getJSONObject("app"));
        L39:
            if ("poll".equals(r0) == false) goto L43;
            return new VKApiPoll().parse(r4.getJSONObject("poll"));
        L43:
            if ("page".equals(r0) == false) goto L47;
            return new VKApiWikiPage().parse(r4.getJSONObject("page"));
        L47:
            if ("album".equals(r0) == true) goto L49;
            return null;
        L49:
            return new VKApiPhotoAlbum().parse(r4.getJSONObject("album"));
        }
    }

    static class b implements Parcelable.Creator<VKAttachments> {
        b() {
        }

        public VKAttachments a(Parcel r2) {
            return new VKAttachments(r2);
        }

        public VKAttachments[] b(int r1) {
            return new VKAttachments[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKAttachments createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKAttachments[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new b();
    }

    public VKAttachments() {
        this.parser = new a(this);
    }

    public VKAttachments(Parcel r5) {
        this.parser = new a(this);
        int r0 = r5.readInt();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L42;
        String r2 = r5.readString();
        if ("photo".equals(r2) == false) goto L9;
        Class r3 = VKApiPhoto.class;
    L7:
        add((VKApiAttachment) r5.readParcelable(r3.getClassLoader()));
    L41:
        r1 = r1 + 1;
        goto L3
    L9:
        if ("video".equals(r2) == false) goto L12;
        r3 = VKApiVideo.class;
        goto L7
    L12:
        if ("audio".equals(r2) == false) goto L15;
        r3 = VKApiAudio.class;
        goto L7
    L15:
        if ("doc".equals(r2) == false) goto L18;
        r3 = VKApiDocument.class;
        goto L7
    L18:
        if ("wall".equals(r2) == false) goto L21;
        r3 = VKApiPost.class;
        goto L7
    L21:
        if ("posted_photo".equals(r2) == false) goto L24;
        r3 = VKApiPostedPhoto.class;
        goto L7
    L24:
        if ("link".equals(r2) == false) goto L27;
        r3 = VKApiLink.class;
        goto L7
    L27:
        if ("note".equals(r2) == false) goto L30;
        r3 = VKApiNote.class;
        goto L7
    L30:
        if ("app".equals(r2) == false) goto L33;
        r3 = VKApiApplicationContent.class;
        goto L7
    L33:
        if ("poll".equals(r2) == false) goto L36;
        r3 = VKApiPoll.class;
        goto L7
    L36:
        if ("page".equals(r2) == false) goto L39;
        r3 = VKApiWikiPage.class;
        goto L7
    L39:
        if ("album".equals(r2) == false) goto L41;
        r3 = VKApiPhotoAlbum.class;
        goto L7
    }

    public VKAttachments(List<? extends VKApiAttachment> r1) {
        super(r1);
        this.parser = new a(this);
    }

    public VKAttachments(JSONArray r2) {
        this.parser = new a(this);
        fill(r2);
    }

    public VKAttachments(JSONObject r2) {
        this.parser = new a(this);
        fill(r2);
    }

    public VKAttachments(VKApiAttachment... r1) {
        super(Arrays.asList(r1));
        this.parser = new a(this);
    }

    @Override // com.vk.sdk.api.model.VKList, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void fill(JSONArray r2) {
        super.fill(r2, this.parser);
    }

    public void fill(JSONObject r2) {
        super.fill(r2, this.parser);
    }

    public String toAttachmentsString() {
        ArrayList r0 = new ArrayList();
        Iterator<VKApiAttachment> r1 = iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        r0.add(r1.next().toAttachmentString());
        goto L4
    L7:
        return com.vk.sdk.util.b.a(r0, ",");
    }

    @Override // com.vk.sdk.api.model.VKList, android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(size());
        Iterator<VKApiAttachment> r5 = iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        VKApiAttachment r0 = r5.next();
        r3.writeString(r0.getType());
        r3.writeParcelable(r0, 0);
        goto L4
    }
}

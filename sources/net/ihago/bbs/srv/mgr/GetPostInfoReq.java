package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetPostInfoReq extends AndroidMessage<GetPostInfoReq, Builder> {
    public static final ProtoAdapter<GetPostInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetPostInfoReq> CREATOR = null;
    public static final Integer DEFAULT_BBS_SHOW_TAG = null;
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    public static final Integer DEFAULT_MY_AGE = null;
    public static final Integer DEFAULT_MY_GENDER = null;
    public static final Boolean DEFAULT_NEED_TAG_ALBUMS = null;
    public static final String DEFAULT_POST_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer bbs_show_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 6)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)
    public final Float lng;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer my_age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer my_gender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean need_tag_albums;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String post_id;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", tag = 2)
    public final PostInfo selector;

    public static final class Builder extends Message.Builder<GetPostInfoReq, Builder> {
        public int bbs_show_tag;
        public float lat;
        public float lng;
        public int my_age;
        public int my_gender;
        public boolean need_tag_albums;
        public String post_id;
        public PostInfo selector;

        public Builder() {
        }

        public Builder bbs_show_tag(Integer r1) {
            this.bbs_show_tag = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPostInfoReq build() {
            return new GetPostInfoReq(this.post_id, this.selector, Float.valueOf(this.lng), Float.valueOf(this.lat), Boolean.valueOf(this.need_tag_albums), Integer.valueOf(this.bbs_show_tag), Integer.valueOf(this.my_gender), Integer.valueOf(this.my_age), super.buildUnknownFields());
        }

        public Builder lat(Float r1) {
            this.lat = r1.floatValue();
            return this;
        }

        public Builder lng(Float r1) {
            this.lng = r1.floatValue();
            return this;
        }

        public Builder my_age(Integer r1) {
            this.my_age = r1.intValue();
            return this;
        }

        public Builder my_gender(Integer r1) {
            this.my_gender = r1.intValue();
            return this;
        }

        public Builder need_tag_albums(Boolean r1) {
            this.need_tag_albums = r1.booleanValue();
            return this;
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }

        public Builder selector(PostInfo r1) {
            this.selector = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPostInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetPostInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
        DEFAULT_NEED_TAG_ALBUMS = Boolean.FALSE;
        DEFAULT_BBS_SHOW_TAG = 0;
        DEFAULT_MY_GENDER = 0;
        DEFAULT_MY_AGE = 0;
    }

    public GetPostInfoReq(String r11, PostInfo r12, Float r13, Float r14, Boolean r15, Integer r16, Integer r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetPostInfoReq(String r2, PostInfo r3, Float r4, Float r5, Boolean r6, Integer r7, Integer r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        this.post_id = r2;
        this.selector = r3;
        this.lng = r4;
        this.lat = r5;
        this.need_tag_albums = r6;
        this.bbs_show_tag = r7;
        this.my_gender = r8;
        this.my_age = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPostInfoReq) == true) goto L8;
        return false;
    L8:
        GetPostInfoReq r6 = (GetPostInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L27;
        if (Internal.equals(this.selector, r6.selector) == false) goto L27;
        if (Internal.equals(this.lng, r6.lng) == false) goto L27;
        if (Internal.equals(this.lat, r6.lat) == false) goto L27;
        if (Internal.equals(this.need_tag_albums, r6.need_tag_albums) == false) goto L27;
        if (Internal.equals(this.bbs_show_tag, r6.bbs_show_tag) == false) goto L27;
        if (Internal.equals(this.my_gender, r6.my_gender) == false) goto L27;
        if (Internal.equals(this.my_age, r6.my_age) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.post_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PostInfo r6 = this.selector;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Float r9 = this.lng;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Float r12 = this.lat;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.need_tag_albums;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.bbs_show_tag;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.my_gender;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.my_age;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.post_id = this.post_id;
        r0.selector = this.selector;
        r0.lng = this.lng.floatValue();
        r0.lat = this.lat.floatValue();
        r0.need_tag_albums = this.need_tag_albums.booleanValue();
        r0.bbs_show_tag = this.bbs_show_tag.intValue();
        r0.my_gender = this.my_gender.intValue();
        r0.my_age = this.my_age.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

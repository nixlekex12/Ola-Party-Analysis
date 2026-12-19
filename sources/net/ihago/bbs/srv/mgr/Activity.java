package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Activity extends AndroidMessage<Activity, Builder> {
    public static final ProtoAdapter<Activity> ADAPTER = null;
    public static final Parcelable.Creator<Activity> CREATOR = null;
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_IMG_URL = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_URL = "";
    public static final Integer DEFAULT_USER_COUNT = null;
    public static final Boolean DEFAULT_USE_BANNER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String img_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean use_banner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer user_count;

    public static final class Builder extends Message.Builder<Activity, Builder> {
        public String id;
        public String img_url;
        public String name;
        public String url;
        public boolean use_banner;
        public int user_count;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Activity build() {
            return new Activity(this.url, this.img_url, this.id, this.name, Integer.valueOf(this.user_count), Boolean.valueOf(this.use_banner), super.buildUnknownFields());
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder img_url(String r1) {
            this.img_url = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder use_banner(Boolean r1) {
            this.use_banner = r1.booleanValue();
            return this;
        }

        public Builder user_count(Integer r1) {
            this.user_count = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Activity> r0 = ProtoAdapter.newMessageAdapter(Activity.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_USER_COUNT = 0;
        DEFAULT_USE_BANNER = Boolean.FALSE;
    }

    public Activity(String r9, String r10, String r11, String r12, Integer r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Activity(String r2, String r3, String r4, String r5, Integer r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.url = r2;
        this.img_url = r3;
        this.id = r4;
        this.name = r5;
        this.user_count = r6;
        this.use_banner = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Activity) == true) goto L8;
        return false;
    L8:
        Activity r6 = (Activity) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.url, r6.url) == false) goto L23;
        if (Internal.equals(this.img_url, r6.img_url) == false) goto L23;
        if (Internal.equals(this.id, r6.id) == false) goto L23;
        if (Internal.equals(this.name, r6.name) == false) goto L23;
        if (Internal.equals(this.user_count, r6.user_count) == false) goto L23;
        if (Internal.equals(this.use_banner, r6.use_banner) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.img_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.user_count;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.use_banner;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.url = this.url;
        r0.img_url = this.img_url;
        r0.id = this.id;
        r0.name = this.name;
        r0.user_count = this.user_count.intValue();
        r0.use_banner = this.use_banner.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

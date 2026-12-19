package net.ihago.room.srv.navigationbar;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BossGetActivityReq extends AndroidMessage<BossGetActivityReq, Builder> {
    public static final ProtoAdapter<BossGetActivityReq> ADAPTER = null;
    public static final Parcelable.Creator<BossGetActivityReq> CREATOR = null;
    public static final String DEFAULT_APP = "";
    public static final String DEFAULT_NAME = "";
    public static final Boolean DEFAULT_NEW_FRAME = null;
    public static final String DEFAULT_OS = "";
    public static final String DEFAULT_REGION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String app;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean new_frame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String os;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String region;

    public static final class Builder extends Message.Builder<BossGetActivityReq, Builder> {
        public String app;
        public String name;
        public boolean new_frame;
        public String os;
        public Page page;
        public String region;

        public Builder() {
        }

        public Builder app(String r1) {
            this.app = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BossGetActivityReq build() {
            return new BossGetActivityReq(this.page, this.region, this.name, this.app, this.os, Boolean.valueOf(this.new_frame), super.buildUnknownFields());
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder new_frame(Boolean r1) {
            this.new_frame = r1.booleanValue();
            return this;
        }

        public Builder os(String r1) {
            this.os = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BossGetActivityReq> r0 = ProtoAdapter.newMessageAdapter(BossGetActivityReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEW_FRAME = Boolean.FALSE;
    }

    public BossGetActivityReq(Page r9, String r10, String r11, String r12, String r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public BossGetActivityReq(Page r2, String r3, String r4, String r5, String r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.page = r2;
        this.region = r3;
        this.name = r4;
        this.app = r5;
        this.os = r6;
        this.new_frame = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BossGetActivityReq) == true) goto L8;
        return false;
    L8:
        BossGetActivityReq r6 = (BossGetActivityReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L23;
        if (Internal.equals(this.region, r6.region) == false) goto L23;
        if (Internal.equals(this.name, r6.name) == false) goto L23;
        if (Internal.equals(this.app, r6.app) == false) goto L23;
        if (Internal.equals(this.os, r6.os) == false) goto L23;
        if (Internal.equals(this.new_frame, r6.new_frame) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.region;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.app;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.os;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.new_frame;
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
        r0.page = this.page;
        r0.region = this.region;
        r0.name = this.name;
        r0.app = this.app;
        r0.os = this.os;
        r0.new_frame = this.new_frame.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

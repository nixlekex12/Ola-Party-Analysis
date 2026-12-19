package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BubbleNotify extends AndroidMessage<BubbleNotify, Builder> {
    public static final ProtoAdapter<BubbleNotify> ADAPTER = null;
    public static final Parcelable.Creator<BubbleNotify> CREATOR = null;
    public static final Long DEFAULT_ACTIVITY_ID = null;
    public static final String DEFAULT_EXTEND = "";
    public static final String DEFAULT_TEXT = "";
    public static final Long DEFAULT_TIME_STAMP = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long activity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long time_stamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String url;

    public static final class Builder extends Message.Builder<BubbleNotify, Builder> {
        public long activity_id;
        public String extend;
        public String text;
        public long time_stamp;
        public String url;

        public Builder() {
        }

        public Builder activity_id(Long r3) {
            this.activity_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BubbleNotify build() {
            return new BubbleNotify(Long.valueOf(this.activity_id), Long.valueOf(this.time_stamp), this.text, this.url, this.extend, super.buildUnknownFields());
        }

        public Builder extend(String r1) {
            this.extend = r1;
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }

        public Builder time_stamp(Long r3) {
            this.time_stamp = r3.longValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BubbleNotify> r0 = ProtoAdapter.newMessageAdapter(BubbleNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACTIVITY_ID = 0L;
        DEFAULT_TIME_STAMP = 0L;
    }

    public BubbleNotify(Long r8, Long r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public BubbleNotify(Long r2, Long r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.activity_id = r2;
        this.time_stamp = r3;
        this.text = r4;
        this.url = r5;
        this.extend = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BubbleNotify) == true) goto L8;
        return false;
    L8:
        BubbleNotify r6 = (BubbleNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.activity_id, r6.activity_id) == false) goto L21;
        if (Internal.equals(this.time_stamp, r6.time_stamp) == false) goto L21;
        if (Internal.equals(this.text, r6.text) == false) goto L21;
        if (Internal.equals(this.url, r6.url) == false) goto L21;
        if (Internal.equals(this.extend, r6.extend) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.activity_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.time_stamp;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.text;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.extend;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.activity_id = this.activity_id.longValue();
        r0.time_stamp = this.time_stamp.longValue();
        r0.text = this.text;
        r0.url = this.url;
        r0.extend = this.extend;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

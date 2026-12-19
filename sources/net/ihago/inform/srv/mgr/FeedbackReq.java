package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FeedbackReq extends AndroidMessage<FeedbackReq, Builder> {
    public static final ProtoAdapter<FeedbackReq> ADAPTER = null;
    public static final Parcelable.Creator<FeedbackReq> CREATOR = null;
    public static final Long DEFAULT_BEGIN = null;
    public static final Long DEFAULT_END = null;
    public static final String DEFAULT_TITLE = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long begin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<FeedbackReq, Builder> {
        public long begin;
        public long end;
        public String title;
        public long uid;

        public Builder() {
        }

        public Builder begin(Long r3) {
            this.begin = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FeedbackReq build() {
            return new FeedbackReq(Long.valueOf(this.uid), this.title, Long.valueOf(this.begin), Long.valueOf(this.end), super.buildUnknownFields());
        }

        public Builder end(Long r3) {
            this.end = r3.longValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FeedbackReq> r0 = ProtoAdapter.newMessageAdapter(FeedbackReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_BEGIN = 0L;
        DEFAULT_END = 0L;
    }

    public FeedbackReq(Long r7, String r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FeedbackReq(Long r2, String r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.title = r3;
        this.begin = r4;
        this.end = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FeedbackReq) == true) goto L8;
        return false;
    L8:
        FeedbackReq r6 = (FeedbackReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.title, r6.title) == false) goto L19;
        if (Internal.equals(this.begin, r6.begin) == false) goto L19;
        if (Internal.equals(this.end, r6.end) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.title;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.begin;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.end;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.title = this.title;
        r0.begin = this.begin.longValue();
        r0.end = this.end.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

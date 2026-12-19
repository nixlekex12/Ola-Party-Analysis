package common;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Page extends AndroidMessage<Page, Builder> {
    public static final ProtoAdapter<Page> ADAPTER = null;
    public static final Parcelable.Creator<Page> CREATOR = null;
    public static final Long DEFAULT_LIMIT = null;
    public static final Long DEFAULT_OFFSET = null;
    public static final Long DEFAULT_SNAP = null;
    public static final Long DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long snap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long total;

    public static final class Builder extends Message.Builder<Page, Builder> {
        public long limit;
        public long offset;
        public long snap;
        public long total;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Page build() {
            return new Page(Long.valueOf(this.snap), Long.valueOf(this.offset), Long.valueOf(this.limit), Long.valueOf(this.total), super.buildUnknownFields());
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }

        public Builder offset(Long r3) {
            this.offset = r3.longValue();
            return this;
        }

        public Builder snap(Long r3) {
            this.snap = r3.longValue();
            return this;
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Page> r0 = ProtoAdapter.newMessageAdapter(Page.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SNAP = 0L;
        DEFAULT_OFFSET = 0L;
        DEFAULT_LIMIT = 0L;
        DEFAULT_TOTAL = 0L;
    }

    public Page(Long r7, Long r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public Page(Long r2, Long r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.snap = r2;
        this.offset = r3;
        this.limit = r4;
        this.total = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Page) == true) goto L8;
        return false;
    L8:
        Page r6 = (Page) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.snap, r6.snap) == false) goto L19;
        if (Internal.equals(this.offset, r6.offset) == false) goto L19;
        if (Internal.equals(this.limit, r6.limit) == false) goto L19;
        if (Internal.equals(this.total, r6.total) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.snap;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.offset;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.limit;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.total;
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
        r0.snap = this.snap.longValue();
        r0.offset = this.offset.longValue();
        r0.limit = this.limit.longValue();
        r0.total = this.total.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

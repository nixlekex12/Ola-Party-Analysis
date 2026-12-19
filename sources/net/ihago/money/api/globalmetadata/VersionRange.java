package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class VersionRange extends AndroidMessage<VersionRange, Builder> {
    public static final ProtoAdapter<VersionRange> ADAPTER = null;
    public static final Parcelable.Creator<VersionRange> CREATOR = null;
    public static final Long DEFAULT_BEGIN = null;
    public static final Long DEFAULT_END = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long begin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> except_list;

    public static final class Builder extends Message.Builder<VersionRange, Builder> {
        public long begin;
        public long end;
        public List<Long> except_list;

        public Builder() {
            this.except_list = Internal.newMutableList();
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
        public VersionRange build() {
            return new VersionRange(Long.valueOf(this.begin), Long.valueOf(this.end), this.except_list, super.buildUnknownFields());
        }

        public Builder end(Long r3) {
            this.end = r3.longValue();
            return this;
        }

        public Builder except_list(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.except_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<VersionRange> r0 = ProtoAdapter.newMessageAdapter(VersionRange.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BEGIN = 0L;
        DEFAULT_END = 0L;
    }

    public VersionRange(Long r2, Long r3, List<Long> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public VersionRange(Long r2, Long r3, List<Long> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.begin = r2;
        this.end = r3;
        this.except_list = Internal.immutableCopyOf("except_list", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof VersionRange) == true) goto L8;
        return false;
    L8:
        VersionRange r6 = (VersionRange) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.begin, r6.begin) == false) goto L17;
        if (Internal.equals(this.end, r6.end) == false) goto L17;
        if (this.except_list.equals(r6.except_list) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.begin;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.end;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.except_list.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.begin = this.begin.longValue();
        r0.end = this.end.longValue();
        r0.except_list = Internal.copyOf(this.except_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetNewTagRsp extends AndroidMessage<GetNewTagRsp, Builder> {
    public static final ProtoAdapter<GetNewTagRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetNewTagRsp> CREATOR = null;
    public static final Boolean DEFAULT_HAVE_NEW = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean have_new;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 4)
    public final List<Integer> item_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long version;

    public static final class Builder extends Message.Builder<GetNewTagRsp, Builder> {
        public BaseRsp base;
        public boolean have_new;
        public List<Integer> item_ids;
        public long version;

        public Builder() {
            this.item_ids = Internal.newMutableList();
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetNewTagRsp build() {
            return new GetNewTagRsp(this.base, Boolean.valueOf(this.have_new), Long.valueOf(this.version), this.item_ids, super.buildUnknownFields());
        }

        public Builder have_new(Boolean r1) {
            this.have_new = r1.booleanValue();
            return this;
        }

        public Builder item_ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.item_ids = r1;
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetNewTagRsp> r0 = ProtoAdapter.newMessageAdapter(GetNewTagRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAVE_NEW = Boolean.FALSE;
        DEFAULT_VERSION = 0L;
    }

    public GetNewTagRsp(BaseRsp r7, Boolean r8, Long r9, List<Integer> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetNewTagRsp(BaseRsp r2, Boolean r3, Long r4, List<Integer> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.base = r2;
        this.have_new = r3;
        this.version = r4;
        this.item_ids = Internal.immutableCopyOf("item_ids", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetNewTagRsp) == true) goto L8;
        return false;
    L8:
        GetNewTagRsp r6 = (GetNewTagRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L19;
        if (Internal.equals(this.have_new, r6.have_new) == false) goto L19;
        if (Internal.equals(this.version, r6.version) == false) goto L19;
        if (this.item_ids.equals(r6.item_ids) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.have_new;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.version;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.item_ids.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.base = this.base;
        r0.have_new = this.have_new.booleanValue();
        r0.version = this.version.longValue();
        r0.item_ids = Internal.copyOf(this.item_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

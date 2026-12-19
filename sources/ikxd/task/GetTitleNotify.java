package ikxd.task;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTitleNotify extends AndroidMessage<GetTitleNotify, Builder> {
    public static final ProtoAdapter<GetTitleNotify> ADAPTER = null;
    public static final Parcelable.Creator<GetTitleNotify> CREATOR = null;
    public static final Long DEFAULT_TITLE_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long title_id;

    public static final class Builder extends Message.Builder<GetTitleNotify, Builder> {
        public long title_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTitleNotify build() {
            return new GetTitleNotify(Long.valueOf(this.title_id), super.buildUnknownFields());
        }

        public Builder title_id(Long r3) {
            this.title_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetTitleNotify> r0 = ProtoAdapter.newMessageAdapter(GetTitleNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TITLE_ID = 0L;
    }

    public GetTitleNotify(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetTitleNotify(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.title_id = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTitleNotify) == true) goto L8;
        return false;
    L8:
        GetTitleNotify r6 = (GetTitleNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.title_id, r6.title_id) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.title_id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.title_id = this.title_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

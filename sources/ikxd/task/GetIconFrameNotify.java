package ikxd.task;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetIconFrameNotify extends AndroidMessage<GetIconFrameNotify, Builder> {
    public static final ProtoAdapter<GetIconFrameNotify> ADAPTER = null;
    public static final Parcelable.Creator<GetIconFrameNotify> CREATOR = null;
    public static final Long DEFAULT_FRAME = null;
    public static final Boolean DEFAULT_ONLYBBS = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long frame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean onlyBBS;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url;

    public static final class Builder extends Message.Builder<GetIconFrameNotify, Builder> {
        public long frame;
        public boolean onlyBBS;
        public String url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetIconFrameNotify build() {
            return new GetIconFrameNotify(Long.valueOf(this.frame), this.url, Boolean.valueOf(this.onlyBBS), super.buildUnknownFields());
        }

        public Builder frame(Long r3) {
            this.frame = r3.longValue();
            return this;
        }

        public Builder onlyBBS(Boolean r1) {
            this.onlyBBS = r1.booleanValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetIconFrameNotify> r0 = ProtoAdapter.newMessageAdapter(GetIconFrameNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FRAME = 0L;
        DEFAULT_ONLYBBS = Boolean.FALSE;
    }

    public GetIconFrameNotify(Long r2, String r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetIconFrameNotify(Long r2, String r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.frame = r2;
        this.url = r3;
        this.onlyBBS = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetIconFrameNotify) == true) goto L8;
        return false;
    L8:
        GetIconFrameNotify r6 = (GetIconFrameNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.frame, r6.frame) == false) goto L17;
        if (Internal.equals(this.url, r6.url) == false) goto L17;
        if (Internal.equals(this.onlyBBS, r6.onlyBBS) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.frame;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.onlyBBS;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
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
        r0.frame = this.frame.longValue();
        r0.url = this.url;
        r0.onlyBBS = this.onlyBBS.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

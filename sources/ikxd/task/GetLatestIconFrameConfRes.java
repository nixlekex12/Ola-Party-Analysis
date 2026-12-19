package ikxd.task;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetLatestIconFrameConfRes extends AndroidMessage<GetLatestIconFrameConfRes, Builder> {
    public static final ProtoAdapter<GetLatestIconFrameConfRes> ADAPTER = null;
    public static final Parcelable.Creator<GetLatestIconFrameConfRes> CREATOR = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.task.LatestIconFrame#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<LatestIconFrame> config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long version;

    public static final class Builder extends Message.Builder<GetLatestIconFrameConfRes, Builder> {
        public List<LatestIconFrame> config;
        public long version;

        public Builder() {
            this.config = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLatestIconFrameConfRes build() {
            return new GetLatestIconFrameConfRes(Long.valueOf(this.version), this.config, super.buildUnknownFields());
        }

        public Builder config(List<LatestIconFrame> r1) {
            Internal.checkElementsNotNull(r1);
            this.config = r1;
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetLatestIconFrameConfRes> r0 = ProtoAdapter.newMessageAdapter(GetLatestIconFrameConfRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VERSION = 0L;
    }

    public GetLatestIconFrameConfRes(Long r2, List<LatestIconFrame> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetLatestIconFrameConfRes(Long r2, List<LatestIconFrame> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.version = r2;
        this.config = Internal.immutableCopyOf("config", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLatestIconFrameConfRes) == true) goto L8;
        return false;
    L8:
        GetLatestIconFrameConfRes r6 = (GetLatestIconFrameConfRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.version, r6.version) == false) goto L15;
        if (this.config.equals(r6.config) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.version;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.config.hashCode();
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
        r0.version = this.version.longValue();
        r0.config = Internal.copyOf(this.config);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

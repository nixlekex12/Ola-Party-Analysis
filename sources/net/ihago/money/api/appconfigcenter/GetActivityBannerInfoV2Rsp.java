package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetActivityBannerInfoV2Rsp extends AndroidMessage<GetActivityBannerInfoV2Rsp, Builder> {
    public static final ProtoAdapter<GetActivityBannerInfoV2Rsp> ADAPTER = null;
    public static final Parcelable.Creator<GetActivityBannerInfoV2Rsp> CREATOR = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.ActivityBannerInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 21)
    public final List<ActivityBannerInfo> infos;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long version;

    public static final class Builder extends Message.Builder<GetActivityBannerInfoV2Rsp, Builder> {
        public List<ActivityBannerInfo> infos;
        public Result result;
        public long sequence;
        public long version;

        public Builder() {
            this.infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetActivityBannerInfoV2Rsp build() {
            return new GetActivityBannerInfoV2Rsp(this.result, Long.valueOf(this.sequence), Long.valueOf(this.version), this.infos, super.buildUnknownFields());
        }

        public Builder infos(List<ActivityBannerInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetActivityBannerInfoV2Rsp> r0 = ProtoAdapter.newMessageAdapter(GetActivityBannerInfoV2Rsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_VERSION = 0L;
    }

    public GetActivityBannerInfoV2Rsp(Result r7, Long r8, Long r9, List<ActivityBannerInfo> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetActivityBannerInfoV2Rsp(Result r2, Long r3, Long r4, List<ActivityBannerInfo> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.sequence = r3;
        this.version = r4;
        this.infos = Internal.immutableCopyOf("infos", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetActivityBannerInfoV2Rsp) == true) goto L8;
        return false;
    L8:
        GetActivityBannerInfoV2Rsp r6 = (GetActivityBannerInfoV2Rsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L19;
        if (Internal.equals(this.version, r6.version) == false) goto L19;
        if (this.infos.equals(r6.infos) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.version;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.infos.hashCode();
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
        r0.result = this.result;
        r0.sequence = this.sequence.longValue();
        r0.version = this.version.longValue();
        r0.infos = Internal.copyOf(this.infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

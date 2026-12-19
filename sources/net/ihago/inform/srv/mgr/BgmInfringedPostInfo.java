package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BgmInfringedPostInfo extends AndroidMessage<BgmInfringedPostInfo, Builder> {
    public static final ProtoAdapter<BgmInfringedPostInfo> ADAPTER = null;
    public static final Parcelable.Creator<BgmInfringedPostInfo> CREATOR = null;
    public static final Integer DEFAULT_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> report_uids;

    public static final class Builder extends Message.Builder<BgmInfringedPostInfo, Builder> {
        public int count;
        public List<Long> report_uids;

        public Builder() {
            this.report_uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BgmInfringedPostInfo build() {
            return new BgmInfringedPostInfo(Integer.valueOf(this.count), this.report_uids, super.buildUnknownFields());
        }

        public Builder count(Integer r1) {
            this.count = r1.intValue();
            return this;
        }

        public Builder report_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.report_uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BgmInfringedPostInfo> r0 = ProtoAdapter.newMessageAdapter(BgmInfringedPostInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COUNT = 0;
    }

    public BgmInfringedPostInfo(Integer r2, List<Long> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BgmInfringedPostInfo(Integer r2, List<Long> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.count = r2;
        this.report_uids = Internal.immutableCopyOf("report_uids", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BgmInfringedPostInfo) == true) goto L8;
        return false;
    L8:
        BgmInfringedPostInfo r6 = (BgmInfringedPostInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.count, r6.count) == false) goto L15;
        if (this.report_uids.equals(r6.report_uids) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.count;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.report_uids.hashCode();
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
        r0.count = this.count.intValue();
        r0.report_uids = Internal.copyOf(this.report_uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

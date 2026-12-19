package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class MatchRecordInfo extends AndroidMessage<MatchRecordInfo, Builder> {
    public static final ProtoAdapter<MatchRecordInfo> ADAPTER = null;
    public static final Parcelable.Creator<MatchRecordInfo> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.pkgame.MatchTip#ADAPTER", tag = 2)
    public final MatchTip tip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> uids;

    public static final class Builder extends Message.Builder<MatchRecordInfo, Builder> {
        public MatchTip tip;
        public List<String> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchRecordInfo build() {
            return new MatchRecordInfo(this.uids, this.tip, super.buildUnknownFields());
        }

        public Builder tip(MatchTip r1) {
            this.tip = r1;
            return this;
        }

        public Builder uids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MatchRecordInfo> r0 = ProtoAdapter.newMessageAdapter(MatchRecordInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public MatchRecordInfo(List<String> r2, MatchTip r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MatchRecordInfo(List<String> r2, MatchTip r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.tip = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchRecordInfo) == true) goto L8;
        return false;
    L8:
        MatchRecordInfo r6 = (MatchRecordInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L15;
        if (Internal.equals(this.tip, r6.tip) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        MatchTip r2 = this.tip;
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
        r0.uids = Internal.copyOf(this.uids);
        r0.tip = this.tip;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

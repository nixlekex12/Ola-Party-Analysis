package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SeatPatternInfo extends AndroidMessage<SeatPatternInfo, Builder> {
    public static final ProtoAdapter<SeatPatternInfo> ADAPTER = null;
    public static final Parcelable.Creator<SeatPatternInfo> CREATOR = null;
    public static final String DEFAULT_PID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> patterns;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pid;

    public static final class Builder extends Message.Builder<SeatPatternInfo, Builder> {
        public List<Integer> patterns;
        public String pid;

        public Builder() {
            this.patterns = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SeatPatternInfo build() {
            return new SeatPatternInfo(this.pid, this.patterns, super.buildUnknownFields());
        }

        public Builder patterns(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.patterns = r1;
            return this;
        }

        public Builder pid(String r1) {
            this.pid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SeatPatternInfo> r0 = ProtoAdapter.newMessageAdapter(SeatPatternInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SeatPatternInfo(String r2, List<Integer> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SeatPatternInfo(String r2, List<Integer> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.pid = r2;
        this.patterns = Internal.immutableCopyOf("patterns", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SeatPatternInfo) == true) goto L8;
        return false;
    L8:
        SeatPatternInfo r6 = (SeatPatternInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.pid, r6.pid) == false) goto L15;
        if (this.patterns.equals(r6.patterns) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.patterns.hashCode();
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
        r0.pid = this.pid;
        r0.patterns = Internal.copyOf(this.patterns);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

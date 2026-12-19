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
public final class FixZombieReq extends AndroidMessage<FixZombieReq, Builder> {
    public static final ProtoAdapter<FixZombieReq> ADAPTER = null;
    public static final Parcelable.Creator<FixZombieReq> CREATOR = null;
    public static final Boolean DEFAULT_DEL = null;
    public static final String DEFAULT_VALID_BEGIN_DATE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean del;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String valid_begin_date;

    public static final class Builder extends Message.Builder<FixZombieReq, Builder> {
        public List<String> cids;
        public boolean del;
        public String valid_begin_date;

        public Builder() {
            this.cids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FixZombieReq build() {
            return new FixZombieReq(this.cids, this.valid_begin_date, Boolean.valueOf(this.del), super.buildUnknownFields());
        }

        public Builder cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cids = r1;
            return this;
        }

        public Builder del(Boolean r1) {
            this.del = r1.booleanValue();
            return this;
        }

        public Builder valid_begin_date(String r1) {
            this.valid_begin_date = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FixZombieReq> r0 = ProtoAdapter.newMessageAdapter(FixZombieReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DEL = Boolean.FALSE;
    }

    public FixZombieReq(List<String> r2, String r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public FixZombieReq(List<String> r2, String r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.cids = Internal.immutableCopyOf("cids", r2);
        this.valid_begin_date = r3;
        this.del = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FixZombieReq) == true) goto L8;
        return false;
    L8:
        FixZombieReq r6 = (FixZombieReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.cids.equals(r6.cids) == false) goto L17;
        if (Internal.equals(this.valid_begin_date, r6.valid_begin_date) == false) goto L17;
        if (Internal.equals(this.del, r6.del) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.cids.hashCode()) * 37;
        String r2 = this.valid_begin_date;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.del;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.cids = Internal.copyOf(this.cids);
        r0.valid_begin_date = this.valid_begin_date;
        r0.del = this.del.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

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
public final class AddUserBackgroundReq extends AndroidMessage<AddUserBackgroundReq, Builder> {
    public static final ProtoAdapter<AddUserBackgroundReq> ADAPTER = null;
    public static final Parcelable.Creator<AddUserBackgroundReq> CREATOR = null;
    public static final String DEFAULT_EXPAND = "";
    public static final Long DEFAULT_EXPIRE = null;
    public static final Integer DEFAULT_ID = null;
    public static final Long DEFAULT_INC_LIFE = null;
    public static final String DEFAULT_SEQ = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String expand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long expire;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long inc_life;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String seq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<AddUserBackgroundReq, Builder> {
        public String expand;
        public long expire;
        public int id;
        public long inc_life;
        public String seq;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddUserBackgroundReq build() {
            return new AddUserBackgroundReq(this.uids, Integer.valueOf(this.id), Long.valueOf(this.expire), Long.valueOf(this.inc_life), this.seq, this.expand, super.buildUnknownFields());
        }

        public Builder expand(String r1) {
            this.expand = r1;
            return this;
        }

        public Builder expire(Long r3) {
            this.expire = r3.longValue();
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder inc_life(Long r3) {
            this.inc_life = r3.longValue();
            return this;
        }

        public Builder seq(String r1) {
            this.seq = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AddUserBackgroundReq> r0 = ProtoAdapter.newMessageAdapter(AddUserBackgroundReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_EXPIRE = 0L;
        DEFAULT_INC_LIFE = 0L;
    }

    public AddUserBackgroundReq(List<Long> r9, Integer r10, Long r11, Long r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public AddUserBackgroundReq(List<Long> r2, Integer r3, Long r4, Long r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.id = r3;
        this.expire = r4;
        this.inc_life = r5;
        this.seq = r6;
        this.expand = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddUserBackgroundReq) == true) goto L8;
        return false;
    L8:
        AddUserBackgroundReq r6 = (AddUserBackgroundReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L23;
        if (Internal.equals(this.id, r6.id) == false) goto L23;
        if (Internal.equals(this.expire, r6.expire) == false) goto L23;
        if (Internal.equals(this.inc_life, r6.inc_life) == false) goto L23;
        if (Internal.equals(this.seq, r6.seq) == false) goto L23;
        if (Internal.equals(this.expand, r6.expand) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.expire;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.inc_life;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.seq;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.expand;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.id = this.id.intValue();
        r0.expire = this.expire.longValue();
        r0.inc_life = this.inc_life.longValue();
        r0.seq = this.seq;
        r0.expand = this.expand;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

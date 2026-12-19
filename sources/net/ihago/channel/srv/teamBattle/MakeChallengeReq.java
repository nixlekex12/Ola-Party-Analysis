package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MakeChallengeReq extends AndroidMessage<MakeChallengeReq, Builder> {
    public static final ProtoAdapter<MakeChallengeReq> ADAPTER = null;
    public static final Parcelable.Creator<MakeChallengeReq> CREATOR = null;
    public static final Integer DEFAULT_CHALLENGECONF = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_GVER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer challengeConf;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long gVer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> gid;

    public static final class Builder extends Message.Builder<MakeChallengeReq, Builder> {
        public int challengeConf;
        public String cid;
        public long gVer;
        public List<String> gid;

        public Builder() {
            this.gid = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MakeChallengeReq build() {
            return new MakeChallengeReq(Integer.valueOf(this.challengeConf), this.cid, this.gid, Long.valueOf(this.gVer), super.buildUnknownFields());
        }

        public Builder challengeConf(Integer r1) {
            this.challengeConf = r1.intValue();
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder gVer(Long r3) {
            this.gVer = r3.longValue();
            return this;
        }

        public Builder gid(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MakeChallengeReq> r0 = ProtoAdapter.newMessageAdapter(MakeChallengeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHALLENGECONF = 0;
        DEFAULT_GVER = 0L;
    }

    public MakeChallengeReq(Integer r7, String r8, List<String> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public MakeChallengeReq(Integer r2, String r3, List<String> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.challengeConf = r2;
        this.cid = r3;
        this.gid = Internal.immutableCopyOf("gid", r4);
        this.gVer = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MakeChallengeReq) == true) goto L8;
        return false;
    L8:
        MakeChallengeReq r6 = (MakeChallengeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.challengeConf, r6.challengeConf) == false) goto L19;
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (this.gid.equals(r6.gid) == false) goto L19;
        if (Internal.equals(this.gVer, r6.gVer) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.challengeConf;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.gid.hashCode()) * 37;
        Long r9 = this.gVer;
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
        r0.challengeConf = this.challengeConf.intValue();
        r0.cid = this.cid;
        r0.gid = Internal.copyOf(this.gid);
        r0.gVer = this.gVer.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

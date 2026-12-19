package net.ihago.channel.srv.mgr;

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
public final class FixZombieRes extends AndroidMessage<FixZombieRes, Builder> {
    public static final ProtoAdapter<FixZombieRes> ADAPTER = null;
    public static final Parcelable.Creator<FixZombieRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.channel.srv.mgr.FixZombieRes$Zombie#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Zombie> zombies;

    public static final class Builder extends Message.Builder<FixZombieRes, Builder> {
        public Result result;
        public List<Zombie> zombies;

        public Builder() {
            this.zombies = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FixZombieRes build() {
            return new FixZombieRes(this.result, this.zombies, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder zombies(List<Zombie> r1) {
            Internal.checkElementsNotNull(r1);
            this.zombies = r1;
            return this;
        }
    }

    public static final class Zombie extends AndroidMessage<Zombie, Builder> {
        public static final ProtoAdapter<Zombie> ADAPTER = null;
        public static final Parcelable.Creator<Zombie> CREATOR = null;
        public static final String DEFAULT_CID = "";
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String cid;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
        public final List<Long> timestamp;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
        public final List<Long> uid;

        public static final class Builder extends Message.Builder<Zombie, Builder> {
            public String cid;
            public List<Long> timestamp;
            public List<Long> uid;

            public Builder() {
                this.uid = Internal.newMutableList();
                this.timestamp = Internal.newMutableList();
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public Zombie build() {
                return new Zombie(this.cid, this.uid, this.timestamp, super.buildUnknownFields());
            }

            public Builder cid(String r1) {
                this.cid = r1;
                return this;
            }

            public Builder timestamp(List<Long> r1) {
                Internal.checkElementsNotNull(r1);
                this.timestamp = r1;
                return this;
            }

            public Builder uid(List<Long> r1) {
                Internal.checkElementsNotNull(r1);
                this.uid = r1;
                return this;
            }
        }

        static {
            ProtoAdapter<Zombie> r0 = ProtoAdapter.newMessageAdapter(Zombie.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
        }

        public Zombie(String r2, List<Long> r3, List<Long> r4) {
            this(r2, r3, r4, ByteString.EMPTY);
        }

        public Zombie(String r2, List<Long> r3, List<Long> r4, ByteString r5) {
            super(ADAPTER, r5);
            this.cid = r2;
            this.uid = Internal.immutableCopyOf("uid", r3);
            this.timestamp = Internal.immutableCopyOf("timestamp", r4);
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof Zombie) == true) goto L8;
            return false;
        L8:
            Zombie r6 = (Zombie) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L17:
            return false;
        L11:
            if (Internal.equals(this.cid, r6.cid) == false) goto L17;
            if (this.uid.equals(r6.uid) == false) goto L17;
            if (this.timestamp.equals(r6.timestamp) == false) goto L17;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L10;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.cid;
            if (r2 == null) goto L7;
            int r3 = r2.hashCode();
        L8:
            int r4 = ((((r1 + r3) * 37) + this.uid.hashCode()) * 37) + this.timestamp.hashCode();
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
            r0.cid = this.cid;
            r0.uid = Internal.copyOf(this.uid);
            r0.timestamp = Internal.copyOf(this.timestamp);
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<FixZombieRes> r0 = ProtoAdapter.newMessageAdapter(FixZombieRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public FixZombieRes(Result r2, List<Zombie> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public FixZombieRes(Result r2, List<Zombie> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.zombies = Internal.immutableCopyOf("zombies", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FixZombieRes) == true) goto L8;
        return false;
    L8:
        FixZombieRes r6 = (FixZombieRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.zombies.equals(r6.zombies) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.zombies.hashCode();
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
        r0.result = this.result;
        r0.zombies = Internal.copyOf(this.zombies);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

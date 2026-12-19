package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FansClubTask extends AndroidMessage<FansClubTask, Builder> {
    public static final ProtoAdapter<FansClubTask> ADAPTER = null;
    public static final Parcelable.Creator<FansClubTask> CREATOR = null;
    public static final Long DEFAULT_GOAL = null;
    public static final Long DEFAULT_PROCESS = null;
    public static final FansClubTaskType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "net.ihago.money.api.fans_club.FansClubTask$Btn#ADAPTER", tag = 6)
    public final Btn btn;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 4)
    public final Long goal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 5)
    public final Long process;

    @WireField(adapter = "net.ihago.money.api.fans_club.FansClubTaskType#ADAPTER", tag = 1)
    public final FansClubTaskType type;

    public static final class Btn extends AndroidMessage<Btn, Builder> {
        public static final ProtoAdapter<Btn> ADAPTER = null;
        public static final Parcelable.Creator<Btn> CREATOR = null;
        public static final Boolean DEFAULT_COMPLETED = null;
        public static final String DEFAULT_JUMP_URL = "";
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final Map<String, String> btn_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
        public final Boolean completed;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final String jump_url;

        public static final class Builder extends Message.Builder<Btn, Builder> {
            public Map<String, String> btn_text;
            public boolean completed;
            public String jump_url;

            public Builder() {
                this.btn_text = Internal.newMutableMap();
            }

            public Builder btn_text(Map<String, String> r1) {
                Internal.checkElementsNotNull(r1);
                this.btn_text = r1;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public Btn build() {
                return new Btn(this.btn_text, this.jump_url, Boolean.valueOf(this.completed), super.buildUnknownFields());
            }

            public Builder completed(Boolean r1) {
                this.completed = r1.booleanValue();
                return this;
            }

            public Builder jump_url(String r1) {
                this.jump_url = r1;
                return this;
            }
        }

        static {
            ProtoAdapter<Btn> r0 = ProtoAdapter.newMessageAdapter(Btn.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_COMPLETED = Boolean.FALSE;
        }

        public Btn(Map<String, String> r2, String r3, Boolean r4) {
            this(r2, r3, r4, ByteString.EMPTY);
        }

        public Btn(Map<String, String> r2, String r3, Boolean r4, ByteString r5) {
            super(ADAPTER, r5);
            this.btn_text = Internal.immutableCopyOf("btn_text", r2);
            this.jump_url = r3;
            this.completed = r4;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof Btn) == true) goto L8;
            return false;
        L8:
            Btn r6 = (Btn) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L17:
            return false;
        L11:
            if (this.btn_text.equals(r6.btn_text) == false) goto L17;
            if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L17;
            if (Internal.equals(this.completed, r6.completed) == false) goto L17;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L13;
            int r1 = ((unknownFields().hashCode() * 37) + this.btn_text.hashCode()) * 37;
            String r2 = this.jump_url;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Boolean r6 = this.completed;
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
            r0.btn_text = Internal.copyOf(this.btn_text);
            r0.jump_url = this.jump_url;
            r0.completed = this.completed.booleanValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    public static final class Builder extends Message.Builder<FansClubTask, Builder> {
        private int _type_value;
        public Btn btn;
        public Map<String, String> desc;
        public long goal;
        public Map<String, String> name;
        public long process;
        public FansClubTaskType type;

        public Builder() {
            this.name = Internal.newMutableMap();
            this.desc = Internal.newMutableMap();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        public Builder btn(Btn r1) {
            this.btn = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FansClubTask build() {
            return new FansClubTask(this.type, this._type_value, this.name, this.desc, Long.valueOf(this.goal), Long.valueOf(this.process), this.btn, super.buildUnknownFields());
        }

        public Builder desc(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.desc = r1;
            return this;
        }

        public Builder goal(Long r3) {
            this.goal = r3.longValue();
            return this;
        }

        public Builder name(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.name = r1;
            return this;
        }

        public Builder process(Long r3) {
            this.process = r3.longValue();
            return this;
        }

        public Builder type(FansClubTaskType r2) {
            this.type = r2;
            if (r2 == FansClubTaskType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<FansClubTask> r0 = ProtoAdapter.newMessageAdapter(FansClubTask.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = FansClubTaskType.LIVING;
        DEFAULT_GOAL = 0L;
        DEFAULT_PROCESS = 0L;
    }

    public FansClubTask(FansClubTaskType r10, int r11, Map<String, String> r12, Map<String, String> r13, Long r14, Long r15, Btn r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public FansClubTask(FansClubTaskType r2, int r3, Map<String, String> r4, Map<String, String> r5, Long r6, Long r7, Btn r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_TYPE.getValue();
        this.type = r2;
        this._type_value = r3;
        this.name = Internal.immutableCopyOf("name", r4);
        this.desc = Internal.immutableCopyOf("desc", r5);
        this.goal = r6;
        this.process = r7;
        this.btn = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FansClubTask) == true) goto L8;
        return false;
    L8:
        FansClubTask r6 = (FansClubTask) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L25;
        if (this.name.equals(r6.name) == false) goto L25;
        if (this.desc.equals(r6.desc) == false) goto L25;
        if (Internal.equals(this.goal, r6.goal) == false) goto L25;
        if (Internal.equals(this.process, r6.process) == false) goto L25;
        if (Internal.equals(this.btn, r6.btn) == false) goto L25;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        FansClubTaskType r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((((r1 + r4) * 37) + this._type_value) * 37) + this.name.hashCode()) * 37) + this.desc.hashCode()) * 37;
        Long r6 = this.goal;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.process;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Btn r12 = this.btn;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.name = Internal.copyOf(this.name);
        r0.desc = Internal.copyOf(this.desc);
        r0.goal = this.goal.longValue();
        r0.process = this.process.longValue();
        r0.btn = this.btn;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}

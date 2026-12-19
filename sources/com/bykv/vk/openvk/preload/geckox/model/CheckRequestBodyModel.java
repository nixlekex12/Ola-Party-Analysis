package com.bykv.vk.openvk.preload.geckox.model;

import com.bykv.vk.openvk.preload.a.a.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CheckRequestBodyModel {

    /* JADX INFO: renamed from: common, reason: collision with root package name */
    @c(a = "common")
    private Common f837common;

    @c(a = "custom")
    private Map<String, Map<String, Object>> custom;

    @c(a = "deployment")
    private Map<String, List<ChannelInfo>> deployment;

    @c(a = "deployments")
    private Map<String, Object> deployments;

    @c(a = "local")
    private Map<String, Map<String, LocalChannel>> local;

    public static class Channel {

        @c(a = "c")
        String channelName;

        @c(a = "l_v")
        public String localVersion;

        public Channel(String r1) {
            this.channelName = r1;
        }
    }

    public static class ChannelInfo {

        @c(a = "channel")
        private String channel;

        @c(a = "local_version")
        private long localVersion;

        public ChannelInfo(String r1, long r2) {
            this.channel = r1;
            this.localVersion = r2;
        }
    }

    public static class Channels {

        @c(a = "channels")
        public List<Channel> channels;

        public Channels() {
            this.channels = new ArrayList();
        }
    }

    public static class Group {

        @c(a = "group_name")
        public String groupName;

        @c(a = "target_channels")
        public List<TargetChannel> targetChannels;

        public Group() {
        }
    }

    public static final enum GroupType extends Enum<GroupType> {
        private static final /* synthetic */ GroupType[] $VALUES = null;
        public static final GroupType HIGHPRIORITY = null;
        public static final GroupType NORMAL = null;
        private String value;

        static {
            GroupType r0 = new GroupType("NORMAL", 0, "normal");
            NORMAL = r0;
            GroupType r1 = new GroupType("HIGHPRIORITY", 1, "high_priority");
            HIGHPRIORITY = r1;
            $VALUES = new GroupType[]{r0, r1};
        }

        private GroupType(String r1, int r2, String r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static GroupType valueOf(String r1) {
            return (GroupType) Enum.valueOf(GroupType.class, r1);
        }

        public static GroupType[] values() {
            return (GroupType[]) $VALUES.clone();
        }

        public final String getValue() {
            return this.value;
        }
    }

    public static class LocalChannel {

        @c(a = "l_v")
        public Long localVersion;

        public LocalChannel() {
        }
    }

    public static class ProcessorParams {

        @c(a = "domain")
        public String domain;

        public ProcessorParams() {
        }
    }

    public static class TargetChannel {

        @c(a = "c")
        public String channelName;

        @c(a = "t_v")
        public Long targetVersion;

        public TargetChannel() {
        }

        public TargetChannel(String r1) {
            this.channelName = r1;
        }

        public TargetChannel(String r1, Long r2) {
            this.channelName = r1;
            this.targetVersion = r2;
        }
    }

    public CheckRequestBodyModel() {
    }

    public void putChannelInfo(String r2, List<ChannelInfo> r3) {
        if (this.deployment != null) goto L5;
        this.deployment = new HashMap();
    L5:
        this.deployment.put(r2, r3);
    }

    public void setCommon(Common r1) {
        this.f837common = r1;
    }

    public void setCustom(Map<String, Map<String, Object>> r1) {
        this.custom = r1;
    }

    public void setDeployments(Map<String, Object> r1) {
        this.deployments = r1;
    }

    public void setLocal(Map<String, Map<String, LocalChannel>> r1) {
        this.local = r1;
    }
}

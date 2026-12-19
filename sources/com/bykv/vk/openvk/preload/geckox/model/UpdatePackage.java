package com.bykv.vk.openvk.preload.geckox.model;

import com.bykv.vk.openvk.preload.a.a.c;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UpdatePackage {
    private String accessKey;

    @c(a = "channel")
    private String channel;

    @c(a = "channel_index")
    private int channelIndex;

    @c(a = RemoteMessageConst.Notification.CONTENT)
    private Content content;

    @c(a = "group_name")
    private String groupName;
    private long localVersion;

    @c(a = "package_type")
    private int packageType;

    @c(a = "package_version")
    private long version;

    public static class Content {

        @c(a = "package")
        private Package fullPackage;

        @c(a = "patch")
        private Package patch;

        @c(a = "strategies")
        private Strategy strategy;

        public Content() {
        }

        static /* synthetic */ Package access$000(Content r0) {
            return r0.fullPackage;
        }

        static /* synthetic */ Package access$002(Content r0, Package r1) {
            r0.fullPackage = r1;
            return r1;
        }

        static /* synthetic */ Package access$100(Content r0) {
            return r0.patch;
        }

        static /* synthetic */ Package access$102(Content r0, Package r1) {
            r0.patch = r1;
            return r1;
        }

        static /* synthetic */ Strategy access$200(Content r0) {
            return r0.strategy;
        }

        static /* synthetic */ Strategy access$202(Content r0, Strategy r1) {
            r0.strategy = r1;
            return r1;
        }
    }

    public static final class FileType {
        public FileType() {
        }
    }

    public static class Package {

        @c(a = "id")
        long id;

        @c(a = "size")
        long length;

        @c(a = "md5")
        String md5;

        @Deprecated
        String url;

        @c(a = "url_list")
        List<String> urlList;

        public Package() {
        }

        public Package(int r3, List<String> r4, String r5) {
            this.id = r3;
            this.urlList = r4;
            this.md5 = r5;
        }

        public long getId() {
            return this.id;
        }

        public long getLength() {
            return this.length;
        }

        public String getMd5() {
            return this.md5;
        }

        public String getUrl() {
            return this.url;
        }

        public List<String> getUrlList() {
            return this.urlList;
        }

        public void setId(int r3) {
            this.id = r3;
        }

        public void setMd5(String r1) {
            this.md5 = r1;
        }

        public void setUrl(String r1) {
            this.url = r1;
        }

        public void setUrlList(List<String> r1) {
            this.urlList = r1;
        }

        public String toString() {
            return "Package{url='" + this.url + "', md5='" + this.md5 + "'}";
        }
    }

    public static class Strategy {

        @c(a = "del_if_download_failed")
        private boolean deleteIfFail;

        @c(a = "del_old_pkg_before_download")
        private boolean deleteOldPackageBeforeDownload;

        @c(a = "need_unzip")
        private boolean needUnzip;

        public Strategy(int r2) {
            boolean r0 = true;
            if (r2 == 1) goto L6;
            r0 = false;
        L6:
            this.deleteIfFail = r0;
        }

        public boolean isDeleteIfFail() {
            return this.deleteIfFail;
        }

        public boolean isDeleteOldPackageBeforeDownload() {
            return this.deleteOldPackageBeforeDownload;
        }

        public boolean isNeedUnzip() {
            return this.needUnzip;
        }

        public void setDeleteIfFail(boolean r1) {
            this.deleteIfFail = r1;
        }

        public void setDeleteOldPackageBeforeDownload(boolean r1) {
            this.deleteOldPackageBeforeDownload = r1;
        }

        public void setNeedUnzip(boolean r1) {
            this.needUnzip = r1;
        }
    }

    public UpdatePackage() {
    }

    public UpdatePackage(long r1, String r3, Package r4, Package r5) {
        this.version = r1;
        this.channel = r3;
        Content r2 = new Content();
        this.content = r2;
        Content.access$002(r2, r4);
        Content.access$102(this.content, r5);
    }

    public String getAccessKey() {
        return this.accessKey;
    }

    public String getChannel() {
        return this.channel;
    }

    public int getChannelIndex() {
        return this.channelIndex;
    }

    public Package getFullPackage() {
        return Content.access$000(this.content);
    }

    public String getGroupName() {
        return this.groupName;
    }

    public long getLocalVersion() {
        return this.localVersion;
    }

    public int getPackageType() {
        return this.packageType;
    }

    public Package getPatch() {
        return Content.access$100(this.content);
    }

    public Strategy getStrategy() {
        return Content.access$200(this.content);
    }

    public long getVersion() {
        return this.version;
    }

    public boolean isFullUpdate() {
        if (getFullPackage() != null) goto L5;
        return false;
    L5:
        if (getFullPackage().getUrlList().size() <= 0) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean isPatchUpdate() {
        if (getPatch() != null) goto L5;
        return false;
    L5:
        if (getPatch().getUrlList().size() <= 0) goto L10;
        return true;
    L10:
        return false;
    }

    public void setAccessKey(String r1) {
        this.accessKey = r1;
    }

    public void setChannel(String r1) {
        this.channel = r1;
    }

    public void setChannelIndex(int r1) {
        this.channelIndex = r1;
    }

    public void setFullPackage(Package r2) {
        Content.access$002(this.content, r2);
    }

    public void setGroupName(String r1) {
        this.groupName = r1;
    }

    public void setLocalVersion(long r1) {
        this.localVersion = r1;
    }

    public void setPatch(Package r2) {
        Content.access$102(this.content, r2);
    }

    public void setStrategy(Strategy r2) {
        Content.access$202(this.content, r2);
    }

    public void setVersion(long r1) {
        this.version = r1;
    }

    public String toString() {
        return "UpdatePackage{version=" + this.version + ", channel='" + this.channel + "', content=" + this.content + ", packageType=" + this.packageType + '}';
    }
}

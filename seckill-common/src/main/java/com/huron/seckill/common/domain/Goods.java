package com.huron.seckill.common.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 商品表
 * </p>
 *
 * @author huron
 * @since 2026-05-12
 */
@Getter
@Setter
@TableName("t_goods")
public class Goods implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商品名称(完整，含规格)
     */
    @TableField("goods_name")
    private String goodsName;

    /**
     * 商品主图(冗余字段，用于列表展示)
     */
    @TableField("goods_img")
    private String goodsImg;

    /**
     * 商品原价
     */
    @TableField("goods_price")
    private BigDecimal goodsPrice;

    /**
     * 商品状态(0:下架 1:上架)
     */
    @TableField("status")
    private Byte status;

    /**
     * 是否删除(0:未删除 1:已删除)
     */
    @TableField("is_deleted")
    private Byte isDeleted;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField("update_time")
    private LocalDateTime updateTime;
}

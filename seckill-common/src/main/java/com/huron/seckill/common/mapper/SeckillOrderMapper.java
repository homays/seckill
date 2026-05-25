package com.huron.seckill.common.mapper;

import com.huron.seckill.common.domain.SeckillOrder;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 秒杀订单表 Mapper 接口
 * </p>
 *
 * @author huron
 * @since 2026-05-12
 */
@Mapper
public interface SeckillOrderMapper extends BaseMapper<SeckillOrder> {

}

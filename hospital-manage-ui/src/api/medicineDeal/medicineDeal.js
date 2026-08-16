import request from '@/utils/request'

// 查询药物信息处理列表
export function listMedicineDeal(query) {
  return request({
    url: '/medicineDeal/medicineDeal/list',
    method: 'get',
    params: query
  })
}

// 查询药物信息处理详细
export function getMedicineDeal(id) {
  return request({
    url: '/medicineDeal/medicineDeal/' + id,
    method: 'get'
  })
}

// 新增药物信息处理
export function addMedicineDeal(data) {
  return request({
    url: '/medicineDeal/medicineDeal',
    method: 'post',
    data: data
  })
}

// 修改药物信息处理
export function updateMedicineDeal(data) {
  return request({
    url: '/medicineDeal/medicineDeal',
    method: 'put',
    data: data
  })
}

// 删除药物信息处理
export function delMedicineDeal(id) {
  return request({
    url: '/medicineDeal/medicineDeal/' + id,
    method: 'delete'
  })
}
